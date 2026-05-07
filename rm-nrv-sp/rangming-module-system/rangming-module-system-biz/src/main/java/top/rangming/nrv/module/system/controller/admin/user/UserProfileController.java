package top.rangming.nrv.module.system.controller.admin.user;

import cn.hutool.core.collection.CollUtil;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.datapermission.core.annotation.DataPermission;
import top.rangming.nrv.module.system.controller.admin.user.vo.profile.UserProfileRespVO;
import top.rangming.nrv.module.system.controller.admin.user.vo.profile.UserProfileUpdatePasswordReqVO;
import top.rangming.nrv.module.system.controller.admin.user.vo.profile.UserProfileUpdateReqVO;
import top.rangming.nrv.module.system.convert.user.UserConvert;
import top.rangming.nrv.module.system.dal.dataobject.dept.DeptDO;
import top.rangming.nrv.module.system.dal.dataobject.dept.PostDO;
import top.rangming.nrv.module.system.dal.dataobject.permission.RoleDO;
import top.rangming.nrv.module.system.dal.dataobject.user.AdminUserDO;
import top.rangming.nrv.module.system.service.dept.DeptService;
import top.rangming.nrv.module.system.service.dept.PostService;
import top.rangming.nrv.module.system.service.permission.PermissionService;
import top.rangming.nrv.module.system.service.permission.RoleService;
import top.rangming.nrv.module.system.service.user.AdminUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import javax.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.util.List;

import static top.rangming.nrv.framework.common.pojo.CommonResult.success;
import static top.rangming.nrv.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - 用户个人中心")
@RestController
@RequestMapping("/system/user/profile")
@Validated
@Slf4j
public class UserProfileController {

    @Resource
    private AdminUserService userService;
    @Resource
    private DeptService deptService;
    @Resource
    private PostService postService;
    @Resource
    private PermissionService permissionService;
    @Resource
    private RoleService roleService;

    @GetMapping("/get")
    @Operation(summary = "获得登录用户信息")
    @DataPermission(enable = false) // 关闭数据权限，避免只查看自己时，查询不到部门。
    public CommonResult<UserProfileRespVO> getUserProfile() {
        // 获得用户基本信息
        AdminUserDO user = userService.getUser(getLoginUserId());
        // 获得用户角色
        List<RoleDO> userRoles = roleService.getRoleListFromCache(permissionService.getUserRoleIdListByUserId(user.getId()));
        // 获得部门信息
        DeptDO dept = user.getDeptId() != null ? deptService.getDept(user.getDeptId()) : null;
        // 获得岗位信息
        List<PostDO> posts = CollUtil.isNotEmpty(user.getPostIds()) ? postService.getPostList(user.getPostIds()) : null;
        return success(UserConvert.INSTANCE.convert(user, userRoles, dept, posts));
    }

    @PutMapping("/update")
    @Operation(summary = "修改用户个人信息")
    public CommonResult<Boolean> updateUserProfile(@Valid @RequestBody UserProfileUpdateReqVO reqVO) {
        userService.updateUserProfile(getLoginUserId(), reqVO);
        return success(true);
    }

    @PutMapping("/update-password")
    @Operation(summary = "修改用户个人密码")
    public CommonResult<Boolean> updateUserProfilePassword(@Valid @RequestBody UserProfileUpdatePasswordReqVO reqVO) {
        userService.updateUserPassword(getLoginUserId(), reqVO);
        return success(true);
    }

    @PostMapping("/update-avatar")
    @Operation(summary = "修改用户头像")
    public CommonResult<String> updateUserProfileAvatar(@RequestParam("avatarFile") MultipartFile avatarFile) {
        // 1. 校验文件
        if (avatarFile == null || avatarFile.isEmpty()) {
            return CommonResult.error(400, "请上传头像文件");
        }
        // 2. 保存图片到本地或云存储（这里以本地为例）
        String fileName = System.currentTimeMillis() + "_" + avatarFile.getOriginalFilename();
        String filePath = "/your/avatar/save/path/" + fileName; // 你可以自定义路径
        try {
            avatarFile.transferTo(new File(filePath));
        } catch (Exception e) {
            return CommonResult.error(500, "头像上传失败: " + e.getMessage());
        }
        // 3. 生成头像URL（假设静态资源映射为 /static/avatar/）
        String avatarUrl = "/static/avatar/" + fileName;
        // 4. 更新用户表的头像字段（伪代码，实际请调用service）
        // userService.updateAvatar(userId, avatarUrl);

        return CommonResult.success(avatarUrl);
    }
}
