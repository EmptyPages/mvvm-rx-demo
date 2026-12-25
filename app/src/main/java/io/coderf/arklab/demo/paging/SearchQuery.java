package io.coderf.arklab.demo.paging;

import io.coderf.arklab.core.bean.PagingQuery;

/**
 * 分页查询参数：搜索关键词。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class SearchQuery extends PagingQuery {

    private final String keyword;

    public SearchQuery(String keyword) {
        this.keyword = keyword;
    }

    public String getKeyword() {
        return keyword;
    }
}
