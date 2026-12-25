package io.coderf.arklab.demo.network;

import java.util.List;

/**
 * GitHub 搜索接口信封（total_count + items），仅作示例，与框架 BaseResponse 无关。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class SearchResultBean {

    private long total_count;
    private List<RepoBean> items;

    public long getTotalCount() {
        return total_count;
    }

    public void setTotalCount(long totalCount) {
        this.total_count = totalCount;
    }

    public List<RepoBean> getItems() {
        return items;
    }

    public void setItems(List<RepoBean> items) {
        this.items = items;
    }
}
