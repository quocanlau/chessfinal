package model;

public class User {
    private int id;
    private String username;
    private String password;
    private String lastBoardState;
    private String lastMoveList;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public String getLastBoardState() {
        return lastBoardState;
    }

    public void setLastBoardState(String lastBoardState) {
        this.lastBoardState = lastBoardState;
    }

    public String getLastMoveList() {
        return lastMoveList;
    }

    public void setLastMoveList(String lastMoveList) {
        this.lastMoveList = lastMoveList;
    }
}
