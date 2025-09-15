package com.example.demo.util;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.transport.UsernamePasswordCredentialsProvider;

import java.io.File;
//https://worktile.com/kb/ask/226673.html
//       <dependency>
//            <groupId>org.eclipse.jgit</groupId>
//            <artifactId>org.eclipse.jgit</artifactId>
//            <version>4.11.0.201803080745-r</version>
//        </dependency>
public class GitDownloader {
    public void downloadFile(String repositoryUrl, String localPath, String branch, String username, String password) throws Exception {
        Git.cloneRepository()
                .setURI(repositoryUrl)
                .setBranch(branch)
                .setCredentialsProvider(new UsernamePasswordCredentialsProvider(username, password))
                .setDirectory(new File(localPath))
                .call();
    }
}