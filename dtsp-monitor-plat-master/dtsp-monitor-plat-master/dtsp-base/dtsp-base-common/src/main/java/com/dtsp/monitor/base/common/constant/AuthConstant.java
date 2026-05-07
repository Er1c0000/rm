package com.dtsp.monitor.base.common.constant;

/**
* @ProjectName: sh-base-common
* @Description: 鉴权常量
* @Author: mlx99
* @Date: 2022/3/4 12:05
* @version v1.0
*/
public class AuthConstant {
    /**
     * 令牌自定义标识
     */
    public static final String HEADER = "Authorization";

    /**
     * rediskey中token的长度
     */
    public static final  Integer TOKEN_LEN = 10;

    /**
     * 令牌前缀
     */
    public static final String TOKEN_PREFIX = "accessToken";


    /**
     * token后缀
     */
    public static final String TOKEN_SUFF = "token_suff";

    /**
     * 用户ID字段
     */
    public static final String DETAILS_TS = "Ts";

    /**
     * 用户名字段
     */
    public static final String DETAILS_SIGN = "Sign";


    /**
     * 每个请求的标识
     */
    public static final String REQUEST_UUID = "request_uuid";

    /**
     * 权限字段
     */
    public static final String PERMISSION = "cnmp_permission";

    /**
     * 权限缓存前缀
     */
    public final static String LOGIN_TOKEN_KEY = PERMISSION + ":login_tokens:";

    /**
     * 授权信息字段
     */
    public static final String AUTHORIZATION_HEADER = PERMISSION + ":authorization";

    /**
     *  用户归属组织
     */
    public static final String INFO_ORG = "info_org";

    /**
     * 权限分隔符
     */
    public static final String AUTH_SPIT = ":";

    /**
     * 权限用户-角色
     */
    public static final String AUTH_USER_ROLE = "user_role";

    /**
     * 权限角色-组织
     */
    public static final String AUTH_ROLE_ORG = "role_org";

    /**
     * 权限组织-租户
     */
    public static final String AUTH_ORG_TENANT = "org_tenant";

    /**
     * 权限租户-项目
     */
    public static final String AUTH_TENANT_PROJECT = "tenant_project";

    /**
     * 权限用户-项目
     */
    public static final String AUTH_USER_PROJECT = "user_project";

    /**
     * 菜单类型-模块
     */
    public static final String MENU_TYPE_MODULE = "module";

    /**
     * null
     */
    public static final String NULL_STRING = "null";

    /**
     * UTF-8 字符集
     */
    public static final String UTF8 = "UTF-8";

    /**
     * GBK 字符集
     */
    public static final String GBK = "GBK";
}
