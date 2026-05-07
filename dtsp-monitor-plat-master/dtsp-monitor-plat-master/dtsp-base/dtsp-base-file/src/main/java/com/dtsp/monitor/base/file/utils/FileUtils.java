package com.dtsp.monitor.base.file.utils;

import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/**
 * 文件处理工具类
 *
 * @author mlx99
 */
public class FileUtils
{
    public static String FILENAME_PATTERN = "[a-zA-Z0-9_\\-\\|\\.\\u4e00-\\u9fa5]+";

    /**
     * 输出指定文件的byte数组
     *
     * @param filePath 文件路径
     * @param os 输出流
     * @return
     */
    public static void writeBytes(String filePath, OutputStream os) throws IOException
    {
        FileInputStream fis = null;
        try
        {
            File file = new File(filePath);
            if (!file.exists())
            {
                throw new FileNotFoundException(filePath);
            }
            fis = new FileInputStream(file);
            byte[] b = new byte[1024];
            int length;
            while ((length = fis.read(b)) > 0)
            {
                os.write(b, 0, length);
            }
        }
        catch (IOException e)
        {
            throw e;
        }
        finally
        {
            if (os != null)
            {
                try
                {
                    os.close();
                }
                catch (IOException e1)
                {
                    e1.printStackTrace();
                }
            }
            if (fis != null)
            {
                try
                {
                    fis.close();
                }
                catch (IOException e1)
                {
                    e1.printStackTrace();
                }
            }
        }
    }

    /**
     * 删除文件
     *
     * @param filePath 文件
     * @return
     */
    public static boolean deleteFile(String filePath)
    {
        boolean flag = false;
        File file = new File(filePath);
        // 路径为文件且不为空则进行删除
        if (file.isFile() && file.exists())
        {
            file.delete();
            flag = true;
        }
        return flag;
    }

    /**
     * 文件名称验证
     *
     * @param filename 文件名称
     * @return true 正常 false 非法
     */
    public static boolean isValidFilename(String filename)
    {
        return filename.matches(FILENAME_PATTERN);
    }

    /**
     * 下载文件名重新编码
     *
     * @param request 请求对象
     * @param fileName 文件名
     * @return 编码后的文件名
     */
    public static String setFileDownloadHeader(HttpServletRequest request, String fileName)
            throws UnsupportedEncodingException
    {
        final String agent = request.getHeader("USER-AGENT");
        String filename = fileName;
        if (agent.contains("MSIE"))
        {
            // IE浏览器
            filename = URLEncoder.encode(filename, "utf-8");
            filename = filename.replace("+", " ");
        }
        else if (agent.contains("Firefox"))
        {
            // 火狐浏览器
            filename = new String(fileName.getBytes(), "ISO8859-1");
        }
        else if (agent.contains("Chrome"))
        {
            // google浏览器
            filename = URLEncoder.encode(filename, "utf-8");
        }
        else
        {
            // 其它浏览器
            filename = URLEncoder.encode(filename, "utf-8");
        }
        return filename;
    }


    /**20200727**/
    /**
     * 获取文件夹下面的所有文件
     * @param oriPath
     * @return
     */
    public static void readfile(final String oriPath, List<File> fileList) {
        try {

            File file = new File(oriPath);
            if (!file.isDirectory()) {
                fileList.add(file);
            } else if (file.isDirectory()) {
                String[] filelist = file.list();
                for (int i = 0; i < filelist.length; i++) {
                    File readfile = new File(oriPath + File.separator + filelist[i]);
                    if (!readfile.isDirectory()) {
                        fileList.add(readfile);
                    } else if (readfile.isDirectory()) {
                        readfile(oriPath + File.separator + filelist[i],fileList);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("readfile()   Exception:" + e.getMessage());
        }
    }
    /**
     * 覆盖性拷贝，可根据参数是否保留原档案
     * @param oriPath
     * @param desPath
     * @return
     */
    public static boolean transferFileByNet(final String oriPath,
                                            final String desPath) {
        return transferFileByNet(oriPath, desPath, true);
    }

    /**
     * 拷贝文件，
     * @param oriPath
     * @param desPath
     * @param overWrite
     * @return
     */
    public static boolean transferFileByNet(final String oriPath,final String desPath, boolean overWrite) {
        boolean result = false;
        if (!"".equals(oriPath) && !"".equals(desPath)) {
            File fDest = new File(desPath), oriFile = new File(oriPath), destFile = fDest.isDirectory() ? new File(fDest, oriFile.getName()) : fDest;
            if (fDest.isDirectory()) {
                if (!fDest.exists()) {
                    fDest.mkdirs();
                }
                destFile = new File(fDest, oriFile.getName());
            } else if (fDest.isFile()) {
                destFile = fDest;
            }
            //System.out.println("oriFile-->"+oriFile);
            //System.out.println("destFile-->"+destFile);

            //System.out.println("*****************************************************");
            if (!destFile.exists()) {
                result = transferMediaFile(oriFile, destFile);
            }else if (destFile.exists() && overWrite) {
                destFile.delete();
                result = transferMediaFile(oriFile, destFile);
            }
        }
        return result;
    }

    private static boolean transferMediaFile(File oriFile, File destFile) {
        boolean re = false;
        FileInputStream fin = null;
        FileOutputStream dout = null;
        try {
            System.out.println("*****************************************************");
            System.out.println("oriFile-->"+oriFile);
            System.out.println("destFile-->"+destFile);
            fin = new FileInputStream(oriFile);
            dout = new FileOutputStream(destFile);
            byte[] b = new byte[1024];
            int len = 0;
            while ((len = fin.read(b)) != -1) {
                dout.write(b, 0, len);
            }
            dout.flush();
            re = true;
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        } finally {
            closeByteStrean(fin, dout);
        }
        return re;
    }

    /**
     * 关闭I/O流
     * @param fin
     * @param dout
     */
    private static void closeByteStrean(FileInputStream fin,
                                        FileOutputStream dout) {
        if (fin != null) {
            try {
                fin.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            fin = null;
        }
        if (dout != null) {
            try {
                dout.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            dout = null;
        }
    }

    /**
     * 将记录写入txt文件保存
     *
     * @param url
     *            文件路径
     * @param str
     *            写入的内容
     */
    public static void write(String url, String str) {
        BufferedWriter bw = null;
        File files = new File(url);
        try {
            if (!files.exists()) {
                files.createNewFile();
            } else {
                files.delete();
                files.createNewFile();
            }
            bw = new BufferedWriter(new FileWriter(files, true));
            bw.newLine();
            bw.write(str);
            bw.flush();
        } catch (IOException e) {

        } finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                }
            }
        }
    }
    /**
     * 删除文件
     * @param file 文件
     */
    public static void delete(File file) {
        if(!file.exists()) return;
        if(file.isFile() || file.list()==null) {
            file.delete();
        }else {
            File[] files = file.listFiles();
            for(File a:files) {
                delete(a);
            }
            file.delete();
        }
    }

    /**
     *  解压文件
     * @param filePath      原文件路径
     * @param odestDir      解压路径
     * @throws Exception
     */
    public static void odestFile(String filePath, String odestDir) throws Exception{
        try {
            String dir = odestDir+"/temp";
            File file = new File(dir);
            if(!file.exists()){
                file.mkdirs();
            }
            // 解压文件
            DeCompressUtil.deCompress(filePath, dir);
            //将解压后的文件拷贝到指定目录
            List<File> fileList = new ArrayList<File>();
            readfile(dir, fileList);
            for (int i = 0; i < fileList.size(); i++) {
                transferFileByNet(fileList.get(i).getAbsolutePath(), odestDir, true);
            }
            //删除解压文件
            File f = new File(dir);
            File[] listFiles = f.listFiles();
            for (int i = 0; i < listFiles.length; i++) {
                if (listFiles[i].isDirectory()) {
                    delete(listFiles[i]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("操作异常:"+ e.toString());
        }

    }

    public static void decmp(MultipartFile file, String odestDir) throws Exception {
        try{
            FileInputStream fins = (FileInputStream) file.getInputStream();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    }
