package io.coderf.arklab.demo.network;

import java.util.Objects;

/**
 * GitHub 仓库条目。字段名与 GitHub JSON 一致，Gson 直接映射。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class RepoBean {

    private long id;
    private String name;
    private String full_name;
    private String description;
    private int stargazers_count;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFullName() {
        return full_name;
    }

    public void setFullName(String fullName) {
        this.full_name = fullName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStargazersCount() {
        return stargazers_count;
    }

    public void setStargazersCount(int stargazersCount) {
        this.stargazers_count = stargazersCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RepoBean repoBean = (RepoBean) o;
        return id == repoBean.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
