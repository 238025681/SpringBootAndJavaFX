package bg.elkabel.low.services;

public enum Pages {
    PAGE_ONE("PageOne"),
    PAGE_TWO("PageTwo"),
    PAGE_THREE("PageThree");

    private String className;

    private Pages(String className) {
        this.className = className;
    }

    public String page() {
        return className;
    }

}
