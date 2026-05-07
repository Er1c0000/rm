package top.rangming.gs.dt169.service.article;

import javax.validation.*;
import top.rangming.gs.dt169.controller.admin.article.vo.ArticlePageReqVO;
import top.rangming.gs.dt169.controller.admin.article.vo.ArticleSaveReqVO;
import top.rangming.gs.dt169.dal.dataobject.article.ArticleDO;
import top.rangming.gs.framework.common.pojo.PageResult;

/**
 * 文章管理 Service 接口
 *
 * @author adminRm01
 */
public interface ArticleService {

    /**
     * 创建文章管理
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createArticle(@Valid ArticleSaveReqVO createReqVO);

    /**
     * 更新文章管理
     *
     * @param updateReqVO 更新信息
     */
    void updateArticle(@Valid ArticleSaveReqVO updateReqVO);

    /**
     * 删除文章管理
     *
     * @param id 编号
     */
    void deleteArticle(Long id);

    /**
     * 获得文章管理
     *
     * @param id 编号
     * @return 文章管理
     */
    ArticleDO getArticle(Long id);

    /**
     * 获得文章管理分页
     *
     * @param pageReqVO 分页查询
     * @return 文章管理分页
     */
    PageResult<ArticleDO> getArticlePage(ArticlePageReqVO pageReqVO);

}