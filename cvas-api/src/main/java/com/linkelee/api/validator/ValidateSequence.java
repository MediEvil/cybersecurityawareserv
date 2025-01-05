package com.linkelee.api.validator;

import javax.validation.GroupSequence;

/**
 * 定义校验顺序，如果AddGroup组失败，则UpdateGroup组不会再校验
 *
 * @author rjt
 */
@GroupSequence({AddValidate.class, UpdateValidate.class})
public interface ValidateSequence {

}
