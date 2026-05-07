package com.dtsp.monitor.base.file.utils;

//import de.innosystec.unrar.Archive;    
//import de.innosystec.unrar.rarfile.FileHeader;   

import com.github.junrar.Archive;
import com.github.junrar.rarfile.FileHeader;
import org.apache.tools.ant.Project;
import org.apache.tools.ant.taskdefs.Expand;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class DeCompressUtil {

    /**
     * 解压zip格式压缩包 对应的是ant.jar
     */
    private static void unzip(String sourceZip, String destDir) throws Exception {
        try {
            Project p = new Project();
            Expand e = new Expand();
            e.setProject(p);
            e.setSrc(new File(sourceZip));
            e.setOverwrite(true);
            e.setDest(new File(destDir));
            /*
             * ant下的zip工具默认压缩编码为UTF-8编码, 而winRAR软件压缩是用的windows默认的GBK或者GB2312编码 所以解压缩时要制定编码格式
             */
            e.setEncoding("gbk");
            e.execute();
        } catch (Exception e) {
            throw e;
        }
    }

    /**
     * 解压rar格式压缩包。
     * 对应的是java-unrar-0.3.jar，但是java-unrar-0.3.jar又会用到commons-logging-1.1.1.jar
     */
	/*
	private static void unrar(String sourceRar, String destDir) throws Exception {
		Archive a = null;
		FileOutputStream fos = null;
		try {
			a = new Archive(new File(sourceRar));
			FileHeader fh = a.nextFileHeader();
			while (fh != null) {
				if (!fh.isDirectory()) {
					// 1 根据不同的操作系统拿到相应的 destDirName 和 destFileName
					String compressFileName = fh.getFileNameString().trim();
					String destFileName = "";
					String destDirName = "";
					// 非windows系统
					if (File.separator.equals("/")) {
						destFileName = destDir + compressFileName.replaceAll("\\\\", "/");
						destDirName = destFileName.substring(0, destFileName.lastIndexOf("/"));
						// windows系统
					} else {
						destFileName = destDir + compressFileName.replaceAll("/", "\\\\");
						destDirName = destFileName.substring(0, destFileName.lastIndexOf("\\"));
					}
					// 2创建文件夹
					File dir = new File(destDirName);
					if (!dir.exists() || !dir.isDirectory()) {
						dir.mkdirs();
					}
					// 3解压缩文件
					fos = new FileOutputStream(new File(destFileName));
					a.extractFile(fh, fos);
					fos.close();
					fos = null;
				}
				fh = a.nextFileHeader();
			}
			a.close();
			a = null;
		} catch (Exception e) {
			throw e;
		} finally {
			if (fos != null) {
				try {
					fos.close();
					fos = null;
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			if (a != null) {
				try {
					a.close();
					a = null;
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}
	*/

    /**
     * 根据原始rar路径，解压到指定文件夹下.
     * 说明：RAR 5.0及以下的版本可以解压，RAR 5.0以上的版本不能解压报如下异常，
     * exception in archive constructor maybe file is encrypted or currupt
     * com.github.junrar.exception.RarException: badRarArchive
     *
     * @param sourceRar rar文件路径
     * @param dstDir  解压到的文件夹路径
     */
    public static void unRarFile(String sourceRar, String dstDir) throws Exception {
        File rarFile = new File(sourceRar);
        if (!rarFile.exists()) {
            rarFile.mkdirs();
        }
        File dstDiretory = new File(dstDir);
        if (!dstDiretory.exists()) {
            dstDiretory.mkdirs();
        }
        try {
            Archive archive = new Archive(new FileInputStream(rarFile));
            if (archive != null) {
                archive.getMainHeader().print(); // 打印文件信息.
                FileHeader fh = archive.nextFileHeader();
                while (fh != null) {
                    if (fh.isDirectory()) {
                        File fol = new File(dstDir + File.separator + fh.getFileNameString());
                        fol.mkdirs();
                    } else {
                        File out = new File(dstDir + File.separator + fh.getFileNameString().trim());
                        try {
                            if (!out.exists()) {
                                if (!out.getParentFile().exists()) {
                                    out.getParentFile().mkdirs();
                                }
                                out.createNewFile();
                            }
                            FileOutputStream os = new FileOutputStream(out);
                            archive.extractFile(fh, os);
                            os.close();
                        } catch (Exception ex) {
                            throw ex;
                        }
                    }
                    fh = archive.nextFileHeader();
                }
                archive.close();
            }
        } catch (Exception e) {
            throw e;
        }
    }

    /**
     * 解压缩
     */
    public static void deCompress(String sourceFile, String destDir) throws Exception {
        // 保证文件夹路径最后是"/"或者"\"
        char lastChar = destDir.charAt(destDir.length() - 1);
        if (lastChar != '/' && lastChar != '\\') {
            destDir += File.separator;
        }
        // 根据类型，进行相应的解压缩
        String type = sourceFile.substring(sourceFile.lastIndexOf(".") + 1);
        if (type.equals("zip")) {
            DeCompressUtil.unzip(sourceFile, destDir);
        } else if (type.equals("rar")) {
            //DeCompressUtil.unrar(sourceFile, destDir);
            DeCompressUtil.unRarFile(sourceFile, destDir);
        } else {
            throw new Exception("只支持zip和rar格式的压缩包！");
        }
    }

    /**
     * 实现将多个文件进行压缩，生成指定目录下的指定名字的压缩文件
     * Parameters: filename ：指定生成的压缩文件的名称
     * temp_path: 指定生成的压缩文件所存放的目录
     * list: List集合：用于存放多个File（文件）
     */
    public static void createZip(String filename, String temp_path, List<File> list) {
        File file = new File(temp_path);
        File zipFile = new File(temp_path + File.separator + filename);
        if (!zipFile.getParentFile().exists()) {
            zipFile.getParentFile().mkdirs();
        }
        InputStream input = null;
        try {
            // ZipOutputStream:此类为以 ZIP 文件格式写入文件实现输出流过滤器。包括对已压缩和未压缩条目的支持。
            ZipOutputStream zipOut = new ZipOutputStream(new FileOutputStream(zipFile));
            zipOut.setComment(file.getName());
            if (file.isDirectory()) {
                for (int i = 0; i < list.size(); ++i) {
                    input = new FileInputStream(list.get(i));
                    zipOut.putNextEntry(new ZipEntry(file.getName() + File.separator + list.get(i).getName()));
                    /*
                     * putNextEntry(ZipEntry e): 开始写入新的 ZIP 文件条目并将流定位到条目数据的开始处。如果仍处于活动状态，则关闭当前条目。
                     * 如果没有为条目指定压缩方法，则使用默认的压缩方法；如果没有为条目设置修改时间，则使用当前时间。
                     *
                     * ZipEntry(String name) 使用指定名称创建新的 ZIP 条目。
                     *
                     * ZipEntry:此类用于表示 ZIP 文件条目。 (文件条目：个人理解为zip压缩文件中的每一个文件)
                     */
                    // zipOut.putNextEntry(new ZipEntry(list.get(i).getName()));
                    int temp = 0;
                    while ((temp = input.read()) != -1) {
                        zipOut.write(temp);
                    }
                    input.close();
                }
            }
            zipOut.close();
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
