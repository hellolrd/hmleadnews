package com.heima.article;


import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.heima.article.ArticleApplication;
import com.heima.article.mapper.ApArticleContentMapper;
import com.heima.article.mapper.ApArticleMapper;
import com.heima.file.service.FileStorageService;
import com.heima.model.article.pojos.ApArticle;
import com.heima.model.article.pojos.ApArticleContent;
import freemarker.template.Configuration;
import freemarker.template.Template;
import org.apache.commons.lang3.StringUtils;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;

@SpringBootTest(classes = ArticleApplication.class)
@RunWith(SpringRunner.class)
public class ArticleFreeMarkerTest {

    @Autowired
    private Configuration configuration;

    @Autowired
    private FileStorageService fileStorageService;


    @Autowired
    private ApArticleMapper apArticleMapper;

    @Autowired
    private ApArticleContentMapper apArticleContentMapper;

    @Test
    public void createStaticUrlTest() {
        try {
            System.out.println("yunxing");

            ApArticleContent apArticleContent = apArticleContentMapper.selectOne(
                    Wrappers.<ApArticleContent>lambdaQuery()
                            .eq(ApArticleContent::getArticleId, 1383827787629252610L)
            );

            System.out.println("查询结果：" + apArticleContent);

            if (apArticleContent != null && StringUtils.isNotBlank(apArticleContent.getContent())) {
                System.out.println("文章内容长度：" + apArticleContent.getContent().length());
                StringWriter out = new StringWriter();
                System.out.println("开始加载模板");

                Template template = configuration.getTemplate("article.ftl");
                System.out.println("模板加载成功");

                Map<String, Object> params = new HashMap<>();
                params.put("content", JSONArray.parseArray(apArticleContent.getContent()));

                template.process(params, out);
                System.out.println("模板生成完成");

                InputStream is = new ByteArrayInputStream(out.toString().getBytes());
                System.out.println("准备上传");

                String path = fileStorageService.uploadHtmlFile(
                        "",
                        apArticleContent.getArticleId() + ".html",
                        is
                );
                System.out.println("上传完成，path=" + path);

                ApArticle article = new ApArticle();
                article.setId(apArticleContent.getArticleId());
                article.setStaticUrl(path);
                apArticleMapper.updateById(article);
                System.out.println("完成上传");
            }
        } catch (Exception e) {
            System.out.println("❌ 发生异常：" + e.getMessage());
            e.printStackTrace(); // 强制打印堆栈
        }
    }


    @Test
    public void testSimple() {
        System.out.println("测试运行成功");
    }
}
