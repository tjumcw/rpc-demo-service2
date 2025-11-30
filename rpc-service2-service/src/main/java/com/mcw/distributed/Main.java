package com.mcw.distributed;

import com.mcw.distributed.annotation.RpcConsumer;
import com.mcw.distributed.bootstrap.AnnotationRpcBootstrap;
import com.mcw.distributed.bootstrap.XmlRpcBootstrap;
import com.mcw.distributed.consumer.RpcProxy;
import com.mcw.distributed.dto.UserDTO;
import com.mcw.distributed.service.UserService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    @RpcConsumer
    private static UserService userService;

    public static void main(String[] args) throws Exception {
        startXmlRpc();
        Thread.sleep(10000L);
        userService =  RpcProxy.create(UserService.class);
        UserDTO mcw = userService.queryUser("mcw");
        System.out.println(mcw);
    }

    public static void startXmlRpc() {
        XmlRpcBootstrap xmlRpcBootstrap = new XmlRpcBootstrap("rpc-config.xml");
        xmlRpcBootstrap.start();
    }

    public static void startAnnotationRpc() {
        AnnotationRpcBootstrap annotationRpcBootstrap = new AnnotationRpcBootstrap("com.mcw.distributed");
        annotationRpcBootstrap.start();
    }
}