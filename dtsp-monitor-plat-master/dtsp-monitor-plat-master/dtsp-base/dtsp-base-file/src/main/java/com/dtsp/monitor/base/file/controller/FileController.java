package com.dtsp.monitor.base.file.controller;

import cn.hutool.core.img.Img;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.ZipUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtsp.monitor.base.common.utils.ResultUtil;
import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.base.file.request.CustomerCardRequest;
import com.dtsp.monitor.base.file.request.FileUploadRequest;
import com.dtsp.monitor.base.file.request.SynchronousRequest;
import com.dtsp.monitor.base.file.service.ICompoundImgService;
import com.dtsp.monitor.base.file.service.IUploadImgService;
import com.dtsp.monitor.base.file.service.OssTemplate;
import com.dtsp.monitor.data.entity.response.OssFile;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Slf4j
@RestController
//@CrossOrigin
public class FileController {

    @Value("${file.path}")
    private String fileUploadPath;
    //private String fileUploadPath = "D:/base/uploadPath/";

    public static String [] imgeType = {"png", "jpg"};

    @Autowired
    @Qualifier("uploadImgToWxServiceImpl")
    private IUploadImgService uploadImgService;
    @Autowired
    @Qualifier("uploadImgToWxServiceImpl")
    private ICompoundImgService compoundImgService;

    @Autowired
    private OssTemplate ossTemplate;

    @PostMapping(value = "/getUploadPath")
    public Result getUploadPath(){
        return ResultUtil.data(fileUploadPath + "/");
    }

    /**
     * 文件上传
     *
     * @param file
     * @return 文件在文件表的id
     */
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<List> upload(@RequestPart("file") MultipartFile file, FileUploadRequest request) throws Exception {
        String contentType = file.getContentType();
        System.out.println("文件类型："+contentType);
        String fileName = file.getOriginalFilename();
        log.info("上传文件，fileName:{}, 文件类型：{}", fileName, contentType);
        //上传地址
        String path = fileUploadPath + File.separator + request.getFileOfName();
        String absolutepath = request.getFileOfName();

        List<String> retList = Lists.newArrayList();
        String org = fileName.substring(fileName.lastIndexOf(".") + 1);
        if (org.equals("zip")) {
            //解压文件
            //System.out.println("Charset:"+CharsetUtil.systemCharset());
            //获取临时目录
            String temp = fileUploadPath + File.separator + "temp" + File.separator + UUID.fastUUID();
            File tempOut = new File(temp);
            //写临时目录
            File files = ZipUtil.unzip(file.getInputStream(), tempOut, CharsetUtil.defaultCharset());
            //File files = ZipUtils.unzip(file.getInputStream(), out, CharsetUtil.systemCharset());//默认系统编码，windows：GBK，linux：UTF-8
            List<String> pathList = sendImageToCloud(files);
            log.info(JSONObject.toJSONString(pathList));
            //拷贝到正式目录
            String finalPath = path;
            pathList.stream().forEach(d->{
                File f = new File(d);
                File df = FileUtil.copy(d, finalPath + File.separator + f.getName(), true);
                if(df.exists()){
                    //拷贝完成，删除临时文件
                    f.delete();
                }
                //retList.add(df.getAbsolutePath());
                retList.add(f.getName());
            });
        }else{
            org = org.toUpperCase(Locale.ROOT);

            //是否需要重写名称
            if (StrUtil.isNotBlank(request.getUpdateName())) {
                absolutepath += request.getUpdateName()+ "." + org;
                path = path + File.separator + request.getUpdateName()+"." + org;
            } else {
                absolutepath += fileName;
                path = path + File.separator + fileName;
            }

            //输出单个文件
            BufferedOutputStream out = FileUtil.getOutputStream(path);
            //写文件
            IoUtil.write(out, true, file.getBytes());

            if(contentType.equals("image/png") || contentType.equals("image/jpeg")){
                if (org.equals("JPG") || org.equals("JPEG") || org.equals("PNG")){
                    //压缩覆盖
                    Img.from(FileUtil.file(path))
                            .setQuality(0.8)//压缩比率
                            .write(FileUtil.file(path));


                    //获取压缩后文件大小
                    long size = FileUtil.size(FileUtil.file(path));
                    if (size > 1024 * 1024 * 1){
                        //文件大于1M  再压缩处理
                        Img.from(FileUtil.file(path))
                                .setQuality(0.15)//压缩比率
                                .write(FileUtil.file(path));

                        //获取压缩后文件大小
                        size = FileUtil.size(FileUtil.file(path));
                        if (size > 1024 * 1024 * 1){
                            log.info("上传压缩后文件大小超过1M：{}", path);
                            return ResultUtil.error("上传文件过大，请先压缩处理，文件大小不可大于1M！");
                        }
                        log.info("上传压缩后文件大小：{}", size);
                    }else{
                        log.info("上传文件大小：{}", size);
                    }

                    //获取文件属性
                    //File files = new File(path);
                    //return ResultUtil.data(absolutepath);
                    //return ResultUtil.data(files.getPath());

                }else{
                    log.info("不处理文件，后缀：{}", org);
                }
            }else if(contentType.equals("video/mp4")){
                 //获取压缩后文件大小
                long  size = FileUtil.size(FileUtil.file(path));
                if (size > 1024 * 1024 * 500){
                    return ResultUtil.error("上传文件过大，请先压缩处理，文件大小不可大于500M！");
                }
            }else{
                log.info("不做处理类型:{}", contentType);
            }
            retList.add(absolutepath);
            //上传微信
            if(request.getFlag() == 1){
                String clouPath = this.uploadImgService.sendImageToCloud(path, request.getAccessToken());
                Map<String,Object> retMap = new HashMap<>(16);
                retMap.put("backgroundUrl", StrUtil.removePrefix(path, fileUploadPath));
                retMap.put("wxBackgroundUrl",clouPath);
                return ResultUtil.data(Lists.newArrayList(retMap));
            }


        }
        return ResultUtil.data(retList);
    }


    @PostMapping(value = "/uploadOSS", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result<OssFile> uploadOSS(@RequestPart("file") MultipartFile file, FileUploadRequest request) throws Exception {
        String folderName = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String fileName = RandomUtil.randomString(32);
        OssFile ossFile = this.ossTemplate.upLoadFile("", fileName, file);
        return ResultUtil.data(ossFile);
    }


    @PostMapping("/wxCard")
    @ResponseBody
    public Result requestWxCard(CustomerCardRequest vo) throws Exception
    {
        if(StrUtil.isBlank(vo.getSchoolcode()) || StrUtil.isBlank(vo.getBackgroundUrl())){
            return ResultUtil.error("参数不能为空");
        }
        log.info("vo->"+ JSONObject.toJSONString(vo));
        String imgPath = this.compoundImgService.comPoundImg(vo.getBackgroundUrl(), vo.getLogoUrl(), vo.getCustInfo());
        String clouPath = this.uploadImgService.sendImageToCloud(imgPath,vo.getAccessToken());
        Map<String,Object> retMap = new HashMap<>();
        retMap.put("cardUrl",clouPath);
        return ResultUtil.data(retMap);
    }


    public List<String> sendImageToCloud(File file){
        List<String> list = Lists.newArrayList();
        if (file.isDirectory()){
            //文件夹
            ArrayList<String> dList = new ArrayList<>();
            list = getAllFileName(file.getPath(), dList);
        }else{
            list.add(file.getAbsolutePath());
        }

        return list;
    }

    public ArrayList<String> getAllFileName(String path, ArrayList<String> list) {
        File file = new File(path);
        //获取全部File
        //返回目录名加文件名
        //添加过滤器
        String[] strings = file.list();
        for (String string : strings) {
            System.out.println(string);
        }
        //这些路径名表示此抽象路径名所表示目录中的文件。
        File[] files = file.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                //过滤只返回图片
               /* String fileName = pathname.getName();
                String org = fileName.substring(fileName.lastIndexOf(".") + 1);
                if(Arrays.asList(imgeType).contains(org)){
                    return true;
                }*/
                return true;
            }
        });
        for (int i = 0; i < files.length; i++) {
            //判断是否是目录，是的话继续递归
            if (files[i].isDirectory()) {
                getAllFileName(files[i].getAbsolutePath(), list);
            } else {
                //否则添加到list
                //获取全部文件名
                //list.add(files[i].getName());
                //获取全部包+文件名
                list.add(files[i].getAbsolutePath());
            }
        }
        return list;
    }

    /**
     * 下载文件
     *
     * @param id
     * @param httpResponse
     */
    @PostMapping("/download")
    public void download(@RequestParam("id") Integer id, HttpServletResponse httpResponse) {
        log.info("下载文件，id:{}", id);
        //fileService.fileDownload(id, httpResponse);
    }

    /**
     * 删除文件
     *
     * @param id
     * @return
     */
    @PostMapping("/delete")
    public Result<Boolean> delete(Integer id) {
        log.info("删除文件，id:{}", id);
        //Boolean aBoolean = fileService.fileDelete(id);
        return ResultUtil.data(true);
    }

    /**
     * 批量删除文件
     *
     * @param req
     * @return
     */
    /*@PostMapping("/batchDelete")
    public Result<Boolean> batchDelete(@RequestBody BatchDeleteReq req) {
        log.info("批量删除文件，ids:{}", JSON.toJSONString(req));
        Boolean aBoolean = fileService.fileDelete(req.getIds());
        return R.ok(aBoolean);
    }*/

    /**
     * 标记文件为已使用/未使用
     *
     * @param id
     * @return
     */
   /* @PostMapping("/flagUse")
    public R<Boolean> flagUse(Integer id, Boolean isUse) {
        log.info("标记文件为已使用/未使用,id:{},isUse:{}", id, isUse);
        Boolean aBoolean = fileService.flagUse(id, isUse);
        return R.ok(aBoolean);
    }*/

    /**
     * 获取文件信息
     *
     * @param id
     * @return
     */
   /* @PostMapping("/getFileInfo")
    public R<SysFileVo> getFileInfo(Integer id) {
        log.info("获取文件信息，id:{}", id);
        SysFile fileInfo = fileService.getFileInfo(id);
        SysFileVo vo = new SysFileVo();
        BeanUtils.copyProperties(fileInfo, vo);
        return R.ok(vo);
    }*/

    /**
     * 批量获取文件信息
     * @param ids
     * @return
     */
   /* @PostMapping("/getFilesInfo")
    public R<List<SysFileVo>> getFilesInfo(@RequestParam List<Integer> ids) {
        log.info("批量获取文件信息，ids:{}", JSON.toJSONString(ids));
        List<SysFile> filesInfo = fileService.getFilesInfo(ids);
        List<SysFileVo> sysFileVos = CustomBeanUtils.copyListProperties(filesInfo, SysFileVo::new);
        return R.ok(sysFileVos);
    }*/

    /**
     * 文件名称模糊查询
     * @param
     * @return
     */
    /*@PostMapping("/getFileList")
    public R<Page<SysFile>> getFileList(@RequestBody FilePageReq filePageReq) {
        log.info("文件名称模糊查询，search:{}", JSON.toJSONString(filePageReq));
        Page<SysFile> getFileList = fileService.getFileList(filePageReq);
        return R.ok(getFileList);
    }*/

    @PostMapping(value = "/synchronous")
    public Result synchronous(SynchronousRequest request) throws Exception {
        Map<String,Object> retMap = new HashMap<>();
        String idfilepath = fileUploadPath + File.separator + request.getIdfilepath();
        String facefilepath = fileUploadPath + File.separator + request.getFacefilepath();
        System.out.println("证件照路径："+idfilepath);
        System.out.println("人脸照路径："+facefilepath);
        File idfile = new File(idfilepath);
        File facefile = new File(facefilepath);
        if(idfile.exists()&&idfile.isDirectory()){//证件照文件夹存在
            if(!facefile.exists()){//人脸支付照文件夹不存在则创建
                facefile.mkdir();
            }else{
                if(facefile.isDirectory()){
                    File[] files = idfile.listFiles();
                    for (File file : files) {
                        if(!file.isDirectory()){
                            FileInputStream fileInputStream = new FileInputStream(file);
                            System.out.println("文件名称："+file.getName());
                            String facepath = facefilepath+file.getName();
                            File face = new File(facepath);
                            if(!face.exists()){
                                face.createNewFile();
                            }else{
                                continue;
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream (face);
                            byte[] buffer= new byte[1024];
                            int len;
                            //将文件流信息读取文件缓存区，如果读取结果不为-1就代表文件没有读取完毕，反之已经读取完毕
                            while ((len=fileInputStream.read(buffer))!=-1) {
                                fileOutputStream.write(buffer, 0, len);
                                fileOutputStream.flush();
                            }
                            fileInputStream.close();
                            fileOutputStream.close();
                        }

                    }
                    retMap.put("code","0");
                }
            }
        }else{
            retMap.put("code","-1");
            retMap.put("msg","证件照不存在，请上传证件照");
        }

        return ResultUtil.data(retMap);
    }

}
