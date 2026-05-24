package org.example.ex_03.aspect;

import jakarta.servlet.http.HttpServletRequest;

import org.example.ex_03.annotation.RequireManagerApproval;
import org.example.ex_03.annotation.RequireOtp;
import org.example.ex_03.exception.ManagerApprovalException;
import org.example.ex_03.exception.OtpValidationException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class SecurityAspect {

    private static final String DEFAULT_OTP = "123456";
    private static final String MANAGER_ROLE = "MANAGER";

    @Around("@annotation(requireOtp)")
    public Object validateOtp(ProceedingJoinPoint joinPoint, RequireOtp requireOtp) throws Throwable {
        String otp = getRequestHeader("X-OTP");
        if (!DEFAULT_OTP.equals(otp)) {
            throw new OtpValidationException("OTP không hợp lệ hoặc không được cung cấp");
        }
        return joinPoint.proceed();
    }

    @Around("@annotation(requireManagerApproval)")
    public Object validateManagerApproval(ProceedingJoinPoint joinPoint, RequireManagerApproval requireManagerApproval) throws Throwable {
        String role = getRequestHeader("X-Role");
        if (!MANAGER_ROLE.equals(role)) {
            throw new ManagerApprovalException("Chỉ MANAGER mới được phép thực hiện hoàn tiền");
        }
        return joinPoint.proceed();
    }

    private String getRequestHeader(String headerName) {
        var requestAttributes = RequestContextHolder.getRequestAttributes();
        if (requestAttributes instanceof ServletRequestAttributes servletRequestAttributes) {
            HttpServletRequest request = servletRequestAttributes.getRequest();
            return request.getHeader(headerName);
        }
        throw new IllegalStateException("Không tìm thấy request hiện tại");
    }
}

