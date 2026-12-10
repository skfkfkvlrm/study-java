package com.oraclejava.macboot.front.common;

import com.oraclejava.macboot.config.annotation.FrontController;
import com.oraclejava.macboot.front.controller.parent.FrontAbstractController;
import org.springframework.web.bind.annotation.ControllerAdvice;

@ControllerAdvice(annotations = FrontController.class)
public class FrontCommonController extends FrontAbstractController {
}
