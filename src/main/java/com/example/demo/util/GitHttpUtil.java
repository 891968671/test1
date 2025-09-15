package com.example.demo.util;

import org.apache.commons.io.FileUtils;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.transport.*;
import java.io.File;

public class GitHttpUtil {

    private static String username ="891968671@qq.com"; //"<你的用户名>";
    private static String password = "zhang1234";//"<你的密码>";
    private static String remoteRepoPath = "https://github.com/891968671/test.git";//"http://<你的远程git地址>.git"; //git地址
    private static String localCodeDir = "D:\\git";//"<window/linux文件夹>"; //本地文件夹
    Git  git=Git.init().setDirectory(new File(localCodeDir)).call();

    public GitHttpUtil() throws GitAPIException {
    }

    private CredentialsProvider createCredential() {
        return new UsernamePasswordCredentialsProvider(username, password);
    }

    public boolean pull() throws GitAPIException {
        boolean pullFlag = true;

        try ( Git git= Git.open(new File(localCodeDir))) {

            git.pull().setCredentialsProvider(createCredential()).setRemoteBranchName("master").setRemote(remoteRepoPath).call();
        } catch (Exception e) {
            e.printStackTrace();
            pullFlag = false;
        }
        return pullFlag;
    }

    public boolean commitAndPush(String filePath, String desc, String content) throws GitAPIException {
        //先先进行pull
        boolean pull = this.pull();
        if (pull) {
            Object fileName="";
            System.out.println(String.format("Pull successful!! filePath:%s,desc:%s", fileName, desc));
        }

        boolean commitAndPushFlag = true;
        try (Git git = Git.open(new File(localCodeDir))) {
            FileUtils.writeStringToFile(
                    new File(localCodeDir, filePath),
                    content,
                    "UTF-8"
            );
            git.add().addFilepattern(filePath).call();
            //提交
            git.commit().setMessage(desc).call();
            //推送到远程
            git.push().setCredentialsProvider(createCredential()).call();
            System.out.println("Commit And Push file " + filePath + " to repository at " + git.getRepository().getDirectory());
        } catch (Exception e) {
            e.printStackTrace();
            commitAndPushFlag = false;
            System.out.println("Commit And Push error! \n" + e.getMessage());
        }
        return commitAndPushFlag;
    }
}