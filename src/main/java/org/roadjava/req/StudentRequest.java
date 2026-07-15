package org.roadjava.req;

public class StudentRequest {
    private int pageNow;
    private int pageSize;
    private int start;
    private String searchKey;

    public int getPageNow() {
        return pageNow;
    }
    public int getStart() {
        return (pageNow - 1) * pageSize;
    }
    public void setPageNow(int pageNow) {
        this.pageNow = pageNow;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public String getSearchKey() {
        return searchKey;
    }

    public void setSearchKey(String searchKey) {
        this.searchKey = searchKey;
    }
}
