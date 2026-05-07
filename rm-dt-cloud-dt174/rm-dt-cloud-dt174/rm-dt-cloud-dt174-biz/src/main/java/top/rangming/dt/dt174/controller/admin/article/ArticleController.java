package top.rangming.dt.dt174.controller.admin.article;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.security.PermitAll;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import static top.rangming.dt.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.dt.framework.common.pojo.CommonResult.success;

import top.rangming.dt.framework.excel.core.util.ExcelUtils;

import top.rangming.dt.framework.apilog.core.annotation.ApiAccessLog;

import top.rangming.dt.dt174.controller.admin.article.vo.ArticlePageReqVO;
import top.rangming.dt.dt174.controller.admin.article.vo.ArticleRespVO;
import top.rangming.dt.dt174.controller.admin.article.vo.ArticleSaveReqVO;
import top.rangming.dt.dt174.dal.dataobject.article.ArticleDO;
import top.rangming.dt.dt174.service.article.ArticleService;

@Tag(name = "管理后台 - 文章管理")
@RestController
@RequestMapping("/dt/article")
@Validated
public class ArticleController {

    @Resource
    private ArticleService articleService;

    @PostMapping("/create")
    @Operation(summary = "创建文章管理")
    @PreAuthorize("@ss.hasPermission('content:article:create')")
    public CommonResult<Long> createArticle(@Valid @RequestBody ArticleSaveReqVO createReqVO) {
        return success(articleService.createArticle(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新文章管理")
    @PreAuthorize("@ss.hasPermission('content:article:update')")
    public CommonResult<Boolean> updateArticle(@Valid @RequestBody ArticleSaveReqVO updateReqVO) {
        articleService.updateArticle(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除文章管理")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('content:article:delete')")
    public CommonResult<Boolean> deleteArticle(@RequestParam("id") Long id) {
        articleService.deleteArticle(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得文章管理")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('content:article:query')")
    public CommonResult<ArticleRespVO> getArticle(@RequestParam("id") Long id) {
        ArticleDO article = articleService.getArticle(id);
        return success(BeanUtils.toBean(article, ArticleRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得文章管理分页")
    //@PreAuthorize("@ss.hasPermission('content:article:query')")
    @PermitAll
    public CommonResult<PageResult<ArticleRespVO>> getArticlePage(@Valid ArticlePageReqVO pageReqVO) {
        PageResult<ArticleDO> pageResult = articleService.getArticlePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ArticleRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出文章管理 Excel")
    @PreAuthorize("@ss.hasPermission('content:article:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportArticleExcel(@Valid ArticlePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ArticleDO> list = articleService.getArticlePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "文章管理.xls", "数据", ArticleRespVO.class,
                        BeanUtils.toBean(list, ArticleRespVO.class));
    }

}