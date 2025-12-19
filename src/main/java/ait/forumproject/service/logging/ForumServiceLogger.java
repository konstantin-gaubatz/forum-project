package ait.forumproject.service.logging;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Service;

@Service
@Slf4j(topic = "ait.forumproject.service.ForumServiceImpl")
@Aspect
public class ForumServiceLogger {

    @Pointcut("execution(public * ait.forumproject.service.ForumServiceImpl.*(Long)) && args(postId)")
    public void findById(Long postId) {}

    @Pointcut("@annotation(ait.forumproject.service.logging.PostLogger)")
    public void annotatedPostLogger() {}

    @Pointcut("execution(public java.util.List<ait.forumproject.dto.forum.PostDto> ait.forumproject.service.ForumServiceImpl.findPosts*(..))")
    public void bulkingFindPosts() {}

    @Before("findById(postId)")
    public void logRequestPostById(Long postId) {
        log.info("Requesting post with ID: {}", postId);
    }

    @AfterReturning("annotatedPostLogger()")
    public void logAnnotatedPostLogger(JoinPoint joinPoint) {
        log.info("Annotated by Post Logger method: {}, DONE!", joinPoint.getSignature().getName());
    }

    @Around("bulkingFindPosts()")
    public Object logBulkingFindPosts(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Object[] args = proceedingJoinPoint.getArgs();
        for (int i = 0; i < args.length; i++) {
            if (args[i] instanceof String str) {
                args[i] = str.toLowerCase();
            }
        }
        long startTime = System.currentTimeMillis();
        Object result = proceedingJoinPoint.proceed(args);
        long endTime = System.currentTimeMillis();
        log.info("method {}, time: {} ms", proceedingJoinPoint.getSignature().getName(), endTime - startTime);
        return result;
    }
}
