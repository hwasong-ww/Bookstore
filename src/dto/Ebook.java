package dto;
/**
        * 전자책 DTO
 * - Product를 상속하고, 전자책에만 필요한 항목을 추가한다.
 */


public class Ebook  extends Product{
    private static final long serialVersionUID = 1L;

    private String fileFormat;

    public Ebook() {

    }
    public Ebook(String title, String author, int price, String fileFormat) {
        super(ProductType.EBOOK, title, author, price);//부모생성자 호출
        this.fileFormat = fileFormat;
    }
    @Override
    public String toString() {
        return super.toString()+",파일포맷: "+fileFormat;
    }

    public String getFileFormat() {
        return fileFormat;
    }

    public void setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
    }
}
