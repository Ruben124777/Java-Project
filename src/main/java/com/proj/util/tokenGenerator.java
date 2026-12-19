package com.proj.util;

import org.apache.commons.lang.RandomStringUtils;

public class tokenGenerator {

    public static String genereteVerifyCode(){

        return RandomStringUtils.random(8, true, true);

    }
}
