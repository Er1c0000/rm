package com.dtsp.monitor.data.system.pub.domain;

import com.dtsp.monitor.base.common.core.domain.BaseEntity;
import com.dtsp.monitor.base.common.annotation.Excel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class DtFile extends BaseEntity {

    private static final long serialVersionUID = 1L;
    /**
     * 自增id
     */
    private Integer id;
    /**
     * 文件id
     */
    @Excel(name = "文件id")
    private Long fileId;
    /**
     * 文件类别，jpg、png、pdf
     */
    @Excel(name = "文件类别，jpg、png、pdf")
    private String fileSubject;
    /**
     * 文件类型 stuimg:学员头像；stufp:学员指纹；coachimg:教练员头像；coachfp:教练员指纹；examinerimg:考核员头像；examinerfp:考核员指纹；securityguardimg:安全员头像；securityguardfg：安全员指纹；vehimg:教练车图片；outletsimg:招生点照片；occupationimg:资格证书图片；voiceprintimg:声纹文件；epdfimg:电子培训部分记录表PDF文件；onlineimg:网络远程学习过程照片；classroom:课堂教学过程照片；simulation:模拟教学过程照片；video:视频文件
     */
    @Excel(name = "文件类型 stuimg:学员头像；stufp:学员指纹；coachimg:教练员头像；coachfp:教练员指纹；examinerimg:考核员头像；examinerfp:考核员指纹；securityguardimg:安全员头像；securityguardfg：安全员指纹；vehimg:教练车图片；outletsimg:招生点照片；occupationimg:资格证书图片；voiceprintimg:声纹文件；epdfimg:电子培训部分记录表PDF文件；onlineimg:网络远程学习过程照片；classroom:课堂教学过程照片；simulation:模拟教学过程照片；video:视频文件")
    private String fileType;
    /**
     * 文件名称
     */
    @Excel(name = "文件名称")
    private String fileName;
    /**
     * 文件路径
     */
    @Excel(name = "文件路径")
    private String filePath;
    /**
     * 文件URL
     */
    @Excel(name = "文件URL")
    private String url;

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    public Long getFileId() {
        return fileId;
    }

    public void setFileSubject(String fileSubject) {
        this.fileSubject = fileSubject;
    }

    public String getFileSubject() {
        return fileSubject;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("fileId", getFileId())
                .append("fileSubject", getFileSubject())
                .append("fileType", getFileType())
                .append("fileName", getFileName())
                .append("filePath", getFilePath())
                .append("url", getUrl())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }

}
