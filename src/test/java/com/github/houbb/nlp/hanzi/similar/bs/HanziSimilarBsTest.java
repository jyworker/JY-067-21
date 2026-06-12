package com.github.houbb.nlp.hanzi.similar.bs;

import org.junit.Test;

/**
 * @author binbin.hou
 * @since 1.0.0
 */
public class HanziSimilarBsTest {

    @Test
    public void simpleTest() {
        double rate = HanziSimilarBs.newInstance()
                .jiegouRate(10)
                .sijiaoRate(8)
                .bushouRate(6)
                .bihuashuRate(2)
                .pinyinRate(1)
                .chaiziRate(8)
                // 初始化
                .init()
                .similar('末', '未');

        System.out.println(rate);
    }

    @Test
    public void similarStringTest() {
        HanziSimilarBs bs = HanziSimilarBs.newInstance()
                .jiegouRate(10)
                .sijiaoRate(8)
                .bushouRate(6)
                .bihuashuRate(2)
                .pinyinRate(1)
                .chaiziRate(8)
                .init();

        double rate1 = bs.similar("大小", "大小");
        System.out.println("相同词语相似度: " + rate1);

        double rate2 = bs.similar("大小", "小大");
        System.out.println("不同顺序词语相似度: " + rate2);

        double rate3 = bs.similar("人民", "人名");
        System.out.println("近音词语相似度: " + rate3);

        double rate4 = bs.similar("中国", "中华人民共和国");
        System.out.println("不等长词语相似度(短→长): " + rate4);

        double rate5 = bs.similar("中华人民共和国", "中国");
        System.out.println("不等长词语相似度(长→短): " + rate5);

        double rate6 = bs.similar("末", "未");
        System.out.println("单字词语相似度: " + rate6);

        double rate7 = bs.similar("测试", "");
        System.out.println("空字符串相似度: " + rate7);
    }

}
