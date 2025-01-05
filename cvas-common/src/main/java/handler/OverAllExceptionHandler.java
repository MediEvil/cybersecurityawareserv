package handler;


import com.linkelee.api.exception.OverAllException;
import com.linkelee.api.model.base.JsonResult;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.AuthorizationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

/**
 * 异常处理器
 *
 * @author rjt
 */
@RestControllerAdvice
@Slf4j
public class OverAllExceptionHandler {

	/**
	 * 处理自定义异常
	 */
	@ExceptionHandler(OverAllException.class)
	public JsonResult handleRRException(OverAllException e){
		JsonResult result = new JsonResult();
		result.put("code", e.getCode());
		result.put("msg", e.getMessage());

		return result;
	}

	@ExceptionHandler(NoHandlerFoundException.class)
	public JsonResult handlerNoFoundException(Exception e) {
		log.error(e.getMessage(), e);
		return JsonResult.error(404, "路径不存在，请检查路径是否正确");
	}

	@ExceptionHandler(DuplicateKeyException.class)
	public JsonResult handleDuplicateKeyException(DuplicateKeyException e){
		log.error(e.getMessage(), e);
		return JsonResult.error("数据库中已存在该记录");
	}

	@ExceptionHandler(AuthorizationException.class)
	public JsonResult handleAuthorizationException(AuthorizationException e){
		log.error(e.getMessage(), e);
		return JsonResult.error("没有权限，请联系管理员授权");
	}

	@ExceptionHandler(Exception.class)
	public JsonResult handleException(Exception e){
		log.error(e.getMessage(), e);
		return JsonResult.error();
	}
}
