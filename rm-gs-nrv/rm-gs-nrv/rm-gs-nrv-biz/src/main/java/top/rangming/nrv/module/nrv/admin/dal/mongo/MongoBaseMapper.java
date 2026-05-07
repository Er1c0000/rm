package top.rangming.nrv.module.nrv.admin.dal.mongo;

import com.mongodb.DBObject;
import com.mongodb.client.result.DeleteResult;
import org.bson.conversions.Bson;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.data.geo.Point;
import org.springframework.data.geo.Polygon;
import top.rangming.nrv.framework.common.pojo.PageResult;


import javax.annotation.Resource;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.List;

public abstract class MongoBaseMapper<T> {

    @Resource
    protected MongoTemplate mongoTemplate;

    public T save(T bean) {
        mongoTemplate.save(bean, getCollection());
        return bean;
    }

    public T findOne(T t) {
        Query query = buildBaseQuery(t);
        return mongoTemplate.findOne(query, getEntityClass(), getCollection());
    }

    public List<T> findList(T t) {
        Query query = buildBaseQuery(t);
        return mongoTemplate.find(query, getEntityClass(), getCollection());
    }


    public T getByPrimaryKey(String id) {
        return mongoTemplate.findById(id, getEntityClass(), getCollection());
    }

    public PageResult<T> findPage(T t, Integer pageIndex, Integer pageSize, List<Sort.Order> orders) {
        Query query = buildBaseQuery(t);
        if (orders != null && !orders.isEmpty()) {
            query.with(Sort.by(orders));
        }
        long total = mongoTemplate.count(query, getCollection());
        query.skip((long) (pageIndex - 1) * pageSize).limit(pageSize);
        List<T> records = mongoTemplate.find(query, getEntityClass(), getCollection());
        return new PageResult<>(records, total);
    }

    public DeleteResult deleteMany(List<String> ids) {
        Query query = new Query(Criteria.where("vehicleNo").in(ids));
        return mongoTemplate.remove(query, getEntityClass(), getCollection());
    }

    public long countDocuments(DBObject query) {
        return mongoTemplate.getCollection(getCollection()).countDocuments((Bson) query);
    }

    public List<T> findPolygonWithin(List<? extends Point> points) {
        Query query = new Query(Criteria.where("position").within(new Polygon(points)));
        return mongoTemplate.find(query, getEntityClass());
    }

    private Query buildBaseQuery(T t) {
        Query query = new Query();
        for (Field field : t.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                Object value = field.get(t);
                if (value != null) {
                    // 直接使用字段名和字段值作为条件
                    query.addCriteria(Criteria.where(field.getName()).is(value));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return query;
    }

    private Update buildBaseUpdate(T t) {
        Update update = new Update();
        for (Field field : t.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                Object value = field.get(t);
                if (value != null) {
                    update.set(field.getName(), value);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return update;
    }

    protected Class<T> getEntityClass() {
        return (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass())
                .getActualTypeArguments()[0];
    }

    protected abstract String getCollection();
}
