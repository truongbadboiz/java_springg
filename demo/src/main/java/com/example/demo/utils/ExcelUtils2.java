package com.example.demo.utils;

import org.jxls.common.Context;
import org.jxls.util.JxlsHelper;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;

public class ExcelUtils2 {

    public static void exportWithTemplate(InputStream templateStream,
                                          OutputStream outputStream,
                                          Map<String, Object> model) throws Exception {
        Context context = new Context();
        model.forEach(context::putVar);
        JxlsHelper.getInstance().processTemplate(templateStream, outputStream, context);
    }
}
