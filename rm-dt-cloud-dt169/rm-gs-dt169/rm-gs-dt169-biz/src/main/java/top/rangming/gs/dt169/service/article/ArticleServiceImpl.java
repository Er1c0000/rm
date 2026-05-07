package top.rangming.gs.dt169.service.article;

import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import top.rangming.gs.dt169.controller.admin.article.vo.ArticlePageReqVO;
import top.rangming.gs.dt169.controller.admin.article.vo.ArticleSaveReqVO;
import top.rangming.gs.dt169.dal.dataobject.article.ArticleDO;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.common.util.object.BeanUtils;

import top.rangming.gs.dt169.dal.mysql.article.ArticleMapper;

import static top.rangming.gs.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.gs.dt169.enums.ErrorCodeConstants.*;

/**
 * 文章管理 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class ArticleServiceImpl implements ArticleService {

    @Resource
    private ArticleMapper articleMapper;

    @Override
    public Long createArticle(ArticleSaveReqVO createReqVO) {
        // 插入
        ArticleDO article = BeanUtils.toBean(createReqVO, ArticleDO.class);
        articleMapper.insert(article);
        // 返回
        return article.getId();
    }

    @Override
    public void updateArticle(ArticleSaveReqVO updateReqVO) {
        // 校验存在
        validateArticleExists(updateReqVO.getId());
        // 更新
        ArticleDO updateObj = BeanUtils.toBean(updateReqVO, ArticleDO.class);
        articleMapper.updateById(updateObj);
    }

    @Override
    public void deleteArticle(Long id) {
        // 校验存在
        validateArticleExists(id);
        // 删除
        articleMapper.deleteById(id);
    }

    private void validateArticleExists(Long id) {
        if (articleMapper.selectById(id) == null) {
            throw exception(ARTICLE_NOT_EXISTS);
        }
    }

    @Override
    public ArticleDO getArticle(Long id) {
        return articleMapper.selectById(id);
    }

    @Override
    public PageResult<ArticleDO> getArticlePage(ArticlePageReqVO pageReqVO) {
        return articleMapper.selectPage(pageReqVO);
    }

}