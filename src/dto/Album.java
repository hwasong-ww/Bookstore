package dto;
/**
 * 음반 DTO
 * - Product를 상속하고, 음반에만 필요한 항목을 추가한다.
 */


public class Album extends Product {
    private static final long serialVersionUID = 1L;

    private int tracks;
    private int playTime;
    public Album(){

    }
    public Album(String title, String author, int price, int tracks, int playTime) {
        super(ProductType.ALBUM, title,author,price);
        this.tracks = tracks;
        this.playTime = playTime;

    }
    @Override
    public String toString() {
        return super.toString()+", 트랙: " + tracks + "곡, 재생시간: " + playTime + "분";

    }

    public int getTracks() {
        return tracks;
    }

    public void setTracks(int tracks) {
        this.tracks = tracks;
    }

    public int getPlayTime() {
        return playTime;
    }

    public void setPlayTime(int playTime) {
        this.playTime = playTime;
    }
}
