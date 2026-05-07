package top.rangming.gs.dt169.dal.mysql.article;

import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.mybatis.core.query.LambdaQueryWrapperX;
import top.rangming.gs.framework.mybatis.core.mapper.BaseMapperX;
import top.rangming.gs.dt169.controller.admin.article.vo.ArticlePageReqVO;
import top.rangming.gs.dt169.dal.dataobject.article.ArticleDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文章管理 Mapper
 *
 * @author adminRm01
 */
@Mapper
public interface ArticleMapper extends BaseMapperX<ArticleDO> {

    default PageResult<ArticleDO> selectPage(ArticlePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ArticleDO>()
                .eqIfPresent(ArticleDO::getCategoryId, reqVO.getCategoryId())
                .eqIfPresent(ArticleDO::getSpuId, reqVO.getSpuId())
                .eqIfPresent(ArticleDO::getTitle, reqVO.getTitle())
                .eqIfPresent(ArticleDO::getAuthor, reqVO.getAuthor())
                .eqIfPresent(ArticleDO::getPicUrl, reqVO.getPicUrl())
                .eqIfPresent(ArticleDO::getIntroduction, reqVO.getIntroduction())
                .eqIfPresent(ArticleDO::getBrowseCount, reqVO.getBrowseCount())
                .eqIfPresent(ArticleDO::getSort, reqVO.getSort())
                .eqIfPresent(ArticleDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ArticleDO::getRecommendHot, reqVO.getRecommendHot())
                .eqIfPresent(ArticleDO::getRecommendBanner, reqVO.getRecommendBanner())
                .eqIfPresent(ArticleDO::getContent, reqVO.getContent())
                .betweenIfPresent(ArticleDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ArticleDO::getId));
    }

}