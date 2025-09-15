package com.example.demo.util;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.storage.file.FileRepositoryBuilder;


import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) throws Exception {
//        gitDownLoader();

//        GitHttpUtil  gitHttpUtil=new GitHttpUtil();
//        gitHttpUtil.pull();

        GitSshUtil gitSshUtil = new GitSshUtil();
        gitSshUtil.clone("master");
    }

    private static void gitDownLoader() {
        GitDownloader downloader = new GitDownloader();
        String repositoryUrl = "https://github.com/891968671/test.git";// "https://github.com/your/repository.git";
        String localPath = "D:\\git"; //"/path/to/local/repository";
        String branch = "master";
        String username = "891968671@qq.com";//"your_username";
        String password = "zhang1234";//"your_password";

        try {
            downloader.downloadFile(repositoryUrl, localPath, branch, username, password);
            System.out.println("File downloaded successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}