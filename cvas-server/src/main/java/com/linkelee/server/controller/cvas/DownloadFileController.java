package com.linkelee.server.controller.cvas;


import java.io.*;

import ch.ethz.ssh2.Connection;
import ch.ethz.ssh2.SCPClient;
import com.linkelee.api.model.base.JsonResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;


@RestController
public class DownloadFileController {


    @PostMapping("/jsonDownload")
    public void jsonDownload(String ip, HttpServletResponse response, String path) {

        //服务器发送给浏览器的数据类型 （不写setHeadder直接打开）
        response.setContentType("application/json");
        //设置以下载方式打开文件
        response.setHeader("content-disposition", "attachment;filename=DarkSytleJson.json");
        //连接linux服务器
        Connection conn = new Connection("localhost", 22);
        try {
            conn.connect();
            //输入连接密码
            boolean isAuthenticated = conn.authenticateWithPassword("root", "Fda@1122ZJXX");
            //校验密码是否正确
            if (isAuthenticated == false) {
                System.err.println("authentication failed");
            }
            //scp执行代码
            SCPClient client = new SCPClient(conn);
            client.get("/usr/local/cvas/file/DarkSytleJson.json", response.getOutputStream());

            conn.close();
        } catch (IOException ex) {
            System.out.println("连接服务器失败");
        }
    }

    @PostMapping("/readJson")
    public String readJson() {

        return getFileContentByPath("/usr/local/cvas/file/", "DarkSytleJson.json");
//        return getFileContentByPath("D://","DarkSytleJson.json");
    }


    public static String getFileContentByPath(String path, String fileName) {
        String content = null;
        File file = new File(path + fileName);
        if (file.exists()) {
            if (file.isFile()) {
                try {
                    BufferedReader input = new BufferedReader(new FileReader(file));
                    StringBuffer buffer = new StringBuffer();
                    String text;
                    while ((text = input.readLine()) != null) {
                        buffer.append(text);
                    }
                    content = buffer.toString();
                } catch (IOException e) {
                    System.err.println("File [" + path + fileName + "] Error!");
                    e.printStackTrace();
                }
            } else {
                System.out.println("File [" + path + fileName + "] is not a file!");
            }
        } else {
            System.out.println("File [" + path + fileName + "] does not exist!");
        }
        return content;
    }

    public static void main(String[] args) {

        System.out.println("读取的内容：" + getFileContentByPath("d:/", "DarkSytleJson.json"));
    }
}
