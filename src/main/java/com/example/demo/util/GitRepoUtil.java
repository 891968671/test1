package com.example.demo.util;

import java.io.File;
import java.io.IOException;

//       <dependency>
//            <groupId>org.eclipse.jgit</groupId>
//            <artifactId>org.eclipse.jgit</artifactId>
//            <version>4.11.0.201803080745-r</version>
//        </dependency>
/***
 * 利用本地git 克隆/拉取代码
 */
public class GitRepoUtil {
    public static void main(String[] args) throws IOException, InterruptedException {
        //克隆  git@github.com:891968671/test.git  https://gitee.com/haojiac/ceui.git
       cloneRepository("https://github.com/891968671/test.git","D:\\testGitRepoUtil");
        //拉取
        pullRepository("D:\\testGitRepoUtil");
    }

    /**
     * 用于克隆git仓库
     * @param repoUrl 仓库地址
     * @param targetDir 仓库克隆到本地的路径
     * @throws IOException 输入输出异常
     * @throws InterruptedException 中断异常
     */
    public static void cloneRepository(String repoUrl, String targetDir) throws IOException, InterruptedException {
        // 创建目标目录
        File target = new File(targetDir);
        if (!target.exists()) {
            target.mkdirs();
        }

        // 构建git命令并执行
        ProcessBuilder pb = new ProcessBuilder("git", "clone", repoUrl, target.getAbsolutePath());
        pb.redirectErrorStream(true);
        Process process = pb.start();

        // 等待命令执行完成
        int exitCode = process.waitFor();
        if (exitCode != 0) {
            throw new RuntimeException("克隆失败： " + repoUrl);
        }
    }

    /**
     * 可能会用到拉取仓库的方法
     * @param path
     * @throws InterruptedException 中断异常
     * @throws IOException 输入输出异常
     */
    public static  void pullRepository(String path) throws InterruptedException, IOException {
        // 创建目标目录
        File target = new File(path);
        if (!target.exists()) {
            target.mkdirs();
        }
        ProcessBuilder processBuilder = new ProcessBuilder("git","pull");
        processBuilder.directory(new File(path));
        processBuilder.redirectErrorStream(true);
        Process start = processBuilder.start();
        int i = start.waitFor();
        if(i!=0){
            throw new RuntimeException("拉取最新代码失败："+ path);
        }

    }

}