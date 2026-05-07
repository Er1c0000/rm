package top.rangming.nrv.module.nrv.admin.controller.admin;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;

import javax.annotation.security.PermitAll;
import java.lang.reflect.Method;
import java.util.List;

@RestController
@RequestMapping("/nrv/invoke")
public class DynamicInvokeController {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping("/invoke")
    @PermitAll
    @TenantIgnore
    public Object invoke(@RequestBody InvokeRequest request) throws Exception {
        // 1. 获取 Bean
        Object bean = applicationContext.getBean(request.getBeanName());
        if (bean == null) {
            throw new RuntimeException("Bean not found: " + request.getBeanName());
        }

        // 2. 获取方法
        Method method = findMethod(bean, request.getMethodName(), request.getParams());
        if (method == null) {
            throw new RuntimeException("Method not found: " + request.getMethodName());
        }

        // 3. 转换参数
        Object[] args = buildArgs(method, request.getParams());

        // 4. 调用方法
        return method.invoke(bean, args);
    }

    private Method findMethod(Object bean, String methodName, List<Object> params) {
        Method[] methods = bean.getClass().getMethods();
        for (Method m : methods) {
            if (!m.getName().equals(methodName)) continue;
            Class<?>[] types = m.getParameterTypes();
            if (params == null && types.length == 0) return m;
            if (params != null && types.length == params.size()) return m;
        }
        return null;
    }

    private Object[] buildArgs(Method method, List<Object> params) {
        if (params == null || params.isEmpty()) return new Object[0];

        Class<?>[] paramTypes = method.getParameterTypes();
        Object[] args = new Object[params.size()];
        for (int i = 0; i < params.size(); i++) {
            Object param = params.get(i);
            Class<?> targetType = paramTypes[i];
            // 使用 Jackson 将 Map 或 JSON 转成实体类
            args[i] = objectMapper.convertValue(param, targetType);
        }
        return args;
    }

    // 请求体
    public static class InvokeRequest {
        private String beanName;
        private String methodName;
        private List<Object> params;

        public String getBeanName() { return beanName; }
        public void setBeanName(String beanName) { this.beanName = beanName; }
        public String getMethodName() { return methodName; }
        public void setMethodName(String methodName) { this.methodName = methodName; }
        public List<Object> getParams() { return params; }
        public void setParams(List<Object> params) { this.params = params; }
    }
}
