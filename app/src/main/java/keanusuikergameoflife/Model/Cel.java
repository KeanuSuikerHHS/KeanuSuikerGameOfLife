package keanusuikergameoflife.Model;

public class Cel {
    int xPos;
    int yPos;
    int celType;

    public Cel(int x, int y, int celType){
        this.xPos = x;
        this.yPos = y;
        this.celType = celType;
    }

    public int getXPos(){
        return this.xPos;
    }
    
    public int getYPos(){
        return this.yPos;
    }

    public int getCelType(){
        return this.celType;
    }

    public void setCelType(int type){
        this.celType = type;
    }
}