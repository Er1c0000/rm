package com.dtsp.monitor.manager.web.controller.common;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.dtsp.monitor.api.file.remote.FileControllerClient;
import com.dtsp.monitor.base.common.config.DtspConfig;
import com.dtsp.monitor.base.common.config.ServerConfig;
import com.dtsp.monitor.base.common.constant.Constants;
import com.dtsp.monitor.base.common.core.domain.AjaxResult;
import com.dtsp.monitor.base.common.utils.DateUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.base.common.utils.file.FileUploadUtils;
import com.dtsp.monitor.base.common.utils.file.FileUtils;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.manager.system.service.ISysConfigService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

/**
 * 通用请求处理
 * 
 * @author sh
 */
@Controller
@RequestMapping("/common")
public class CommonController
{
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    @Autowired
    private ServerConfig serverConfig;
    @Autowired
    private FileControllerClient fileControllerClient;
    @Autowired
    private ISysConfigService sysConfigService;

    private static final String FILE_DELIMETER = ",";

    private String prefix = "core/common";



    /**
     * 跳转审核、备案、拉黑通用原因页面
     */
    @GetMapping(value = { "/reason/{ids}/{status}" })
    public String selectCityTree(@PathVariable(value = "ids", required = false) String ids,@PathVariable(value = "status", required = false) String status, ModelMap mmap)
    {
        mmap.put("ids", ids);
        mmap.put("status", status);
        return prefix + "/reason";
    }
    /**
     * 通用下载请求
     * 
     * @param fileName 文件名称
     * @param delete 是否删除
     */
    @GetMapping("/download")
    public void fileDownload(String fileName, Boolean delete, HttpServletResponse response, HttpServletRequest request)
    {
        try
        {
            if (!FileUtils.checkAllowDownload(fileName))
            {
                throw new Exception(StringUtils.format("文件名称({})非法，不允许下载。 ", fileName));
            }
            String realFileName = System.currentTimeMillis() + fileName.substring(fileName.indexOf("_") + 1);
            String filePath = DtspConfig.getDownloadPath() + fileName;

            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, realFileName);
            FileUtils.writeBytes(filePath, response.getOutputStream());
            if (delete)
            {
                FileUtils.deleteFile(filePath);
            }
        }
        catch (Exception e)
        {
            log.error("下载文件失败", e);
        }
    }

    /**
     * 通用上传请求（单个）
     */
    @PostMapping("/upload")
    @ResponseBody
    public AjaxResult uploadFile(MultipartFile file) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = DtspConfig.getUploadPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;
            AjaxResult ajax = AjaxResult.success();
            ajax.put("url", url);
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 通用上传请求（多个）
     */
    @PostMapping("/uploads")
    @ResponseBody
    public AjaxResult uploadFiles(List<MultipartFile> files) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = DtspConfig.getUploadPath();
            List<String> urls = new ArrayList<String>();
            List<String> fileNames = new ArrayList<String>();
            List<String> newFileNames = new ArrayList<String>();
            List<String> originalFilenames = new ArrayList<String>();
            for (MultipartFile file : files)
            {
                // 上传并返回新文件名称
                String fileName = FileUploadUtils.upload(filePath, file);
                String url = serverConfig.getUrl() + fileName;
                urls.add(url);
                fileNames.add(fileName);
                newFileNames.add(FileUtils.getName(fileName));
                originalFilenames.add(file.getOriginalFilename());
            }
            AjaxResult ajax = AjaxResult.success();
            ajax.put("urls", StringUtils.join(urls, FILE_DELIMETER));
            ajax.put("fileNames", StringUtils.join(fileNames, FILE_DELIMETER));
            ajax.put("newFileNames", StringUtils.join(newFileNames, FILE_DELIMETER));
            ajax.put("originalFilenames", StringUtils.join(originalFilenames, FILE_DELIMETER));
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 本地资源通用下载
     */
    @GetMapping("/download/resource")
    public void resourceDownload(String resource, HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        try
        {
            if (!FileUtils.checkAllowDownload(resource))
            {
                throw new Exception(StringUtils.format("资源文件({})非法，不允许下载。 ", resource));
            }
            // 本地资源路径
            String localPath = DtspConfig.getProfile();
            // 数据库资源地址
            String downloadPath = localPath + StringUtils.substringAfter(resource, Constants.RESOURCE_PREFIX);
            // 下载名称
            String downloadName = StringUtils.substringAfterLast(downloadPath, "/");
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, downloadName);
            FileUtils.writeBytes(downloadPath, response.getOutputStream());
        }
        catch (Exception e)
        {
            log.error("下载文件失败", e);
        }
    }

    @PostMapping("/uploadToFileService")
    @ResponseBody
    public AjaxResult uploadFileService(MultipartFile file) throws Exception
    {
        try
        {
            System.out.println("文件类型："+file.getContentType());
            String config = sysConfigService.selectConfigByKey("sh_img_url_prex");
            String nowDate = DateUtils.dateTime();
            String nowTime = DateUtils.timeNow();
            String updateName = nowDate + nowTime + new SecureRandom().nextInt(10000);//文件名
            String fileOfName = "common/";//文件路径
            int flag = 0;//是否上传微信：0-不传，1-上传微信
            //上传文件
            System.out.println(file.getOriginalFilename());
            Result result =  fileControllerClient.upload(file,updateName
                    ,fileOfName,flag);
            if (!result.isSuccess()){
                /*log.info("用户照片上传失败【{}】",result.getRetmsg());*/
                return AjaxResult.error("上传图片失败！");
            }
            String photourl = JSONArray.parseArray(JSON.toJSONString(result.getResult())).get(0).toString();
            String url = StringUtils.isNotNull(config) ? config+photourl : photourl;
            log.info("上传图片返回地址："+url);
            AjaxResult ajax = AjaxResult.success();
            ajax.put("url", url);
            return ajax;
        }
        catch (Exception e)
        {
            log.error("上传文件失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    @PostMapping("/uploadftl")
    @ResponseBody
    public AjaxResult uploadFtlFile(MultipartFile file) throws Exception
    {
        try
        {
            String path = "/contract/template/";
            // 上传文件路径
            String filePath = DtspConfig.getUpload()+path;
            // 上传并返回新文件名称
            System.out.println("filePath:"+filePath);
            String fileName = FileUploadUtils.uploadftl(filePath, file);
            System.out.println(fileName);
            //String url = serverConfig.getUrl() + fileName;
            //String url = path + fileName;
            AjaxResult ajax = AjaxResult.success();
            ajax.put("url", fileName);
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }

    @PostMapping("/uploadphoto")
    @ResponseBody
    public AjaxResult uploadphoto(MultipartFile file) throws Exception
    {
        /*try
        {
            String path = "/contract/template/";
            // 上传文件路径
            String filePath = SHConfig.getUpload()+path;
            // 上传并返回新文件名称
            System.out.println("filePath:"+filePath);
            String fileName = FileUploadUtils.uploadftl(filePath, file);
            //String url = serverConfig.getUrl() + fileName;
            //String url = path + fileName;
            AjaxResult ajax = AjaxResult.success();
            ajax.put("url", fileName);
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }*/
        return AjaxResult.error();
    }

    @PostMapping("/uploadphotos")
    @ResponseBody
    public AjaxResult uploadphotos(List<MultipartFile> files) throws Exception
    {
        try
        {
            String path = "/drivephotos/";
            // 上传文件路径
            String filePath = DtspConfig.getUpload()+path;
            System.out.println(filePath);
            List<String> urls = new ArrayList<String>();
            List<String> fileNames = new ArrayList<String>();
            List<String> newFileNames = new ArrayList<String>();
            List<String> originalFilenames = new ArrayList<String>();
            for (MultipartFile file : files)
            {
                // 上传并返回新文件名称
                String fileName = FileUploadUtils.uploadphoto(filePath, file);
                System.out.println(fileName);
                //String url = serverConfig.getUrl() + "/" + fileName;
                urls.add(fileName);
                fileNames.add(fileName);
                newFileNames.add(FileUtils.getName(fileName));
                originalFilenames.add(file.getOriginalFilename());
            }
            AjaxResult ajax = AjaxResult.success();
            ajax.put("urls", StringUtils.join(urls, FILE_DELIMETER));
            ajax.put("fileNames", StringUtils.join(fileNames, FILE_DELIMETER));
            ajax.put("newFileNames", StringUtils.join(newFileNames, FILE_DELIMETER));
            ajax.put("originalFilenames", StringUtils.join(originalFilenames, FILE_DELIMETER));
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }
}
