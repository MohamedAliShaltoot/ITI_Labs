#include <iostream>
#include "graphics.h"


using namespace std;


class Shape
{
    protected:
    int myColor;
    public:
    void SetMyColor(int _mycolor){myColor=_mycolor;}
    int GetMyColor(){return myColor;}
    Shape()
    {
        myColor=0;
    }
    Shape(int _color)
    {
        myColor=_color;
    }
    ~Shape(){}
    virtual void draw()=0;
};
class Point {
    private:
        int x;
        int y;

    public:
        Point(){x=y=0;
       // cout<<"point default ctor"<<endl;
        }
        Point(int _x, int _y){x=_x;y=_y;
       // cout<<"point 2Params ctor"<<endl;
        }
        int getX(){return x;}
        int getY(){return y;}
        void setX(int _x){x=_x;}
        void setY(int _y){y=_y;}


};

class MyLine :public Shape{
    private:
        Point start;
        Point end;
       // int myColor;

    public:
        MyLine(){myColor=0;}
        MyLine(int x1, int y1, int x2, int y2, int _myColor) : Shape(_myColor){
            start.setX(x1);start.setY(y1);
            end.setX(x2);end.setY(y2);

        }

        Point getStart(){return start;}
        Point getEnd(){return end;}
        void setStart(Point _start){start = _start;}
        void setEnd(Point _end){end = _end;}

        void draw(){
            setcolor(myColor);
            line(start.getX(),start.getY(),end.getX(),end.getY());
        }
};

class Rect :public Shape{
    private:
        Point start;
        Point end;
       // int myColor;

    public:
        Rect(){myColor = 0;
       // cout<<"Rect default ctor"<<endl;
        }
        Rect(int x1, int y1, int x2, int y2, int _myColor)
        :start(x1,y1),end(x2,y2) ,  Shape(_myColor){
         //   myColor = _color;
//            cout<<"Rect params ctor"<<endl;
        }
        void draw(){
            setcolor(myColor);
            rectangle(start.getX(),start.getY(),end.getX(),end.getY());
        }

};

class MyCircle :public Shape{
    private:
        int radius;
        Point center;
       // int myColor;
    public:
        MyCircle(){myColor=0;
        //cout<<"MyCircle default ctor"<<endl;
        }
        MyCircle(int _x, int _y, int _radius, int _myColor): Shape(_myColor){
            center.setX(_x);
            center.setY(_y);
            radius = _radius;
           // myColor = _myColor;
//            cout<<"MyCircle params ctor"<<endl;
        }

        Point getCenter(){return center;}
        int getRadius(){return radius;}
        void setRadius(int _radius){radius = _radius;}
        void setEnd(Point _center){center = _center;}

        void draw(){
            setcolor(myColor);
            circle(center.getX(), center.getY(), radius);
        }


};
class MyTriangle :public Shape{
    private:
        Point p1, p2, p3;
       // int myColor;
    public:
        MyTriangle(int x1,int y1, int x2, int y2, int x3, int y3,int _myColor) : Shape(_myColor){
            p1.setX(x1);
            p2.setX(x2);
            p3.setX(x3);
            p1.setY(y1);
            p2.setY(y2);
            p3.setY(y3);
           // myColor = _myColor;
        }

        void draw(){
            setcolor(myColor);
            line(p1.getX(),p1.getY(),p2.getX(),p2.getY());
            line(p2.getX(),p2.getY(),p3.getX(),p3.getY());
            line(p3.getX(),p3.getY(),p1.getX(),p1.getY());

        }
};
class Picture
{
    private:
   Shape** sPtr;
    int sSize;


    public:
     Picture()
    {
        sPtr=NULL;
        sSize=0;
    }
    //set relationship
    void SetShapes(Shape** _sPtr,int _sSize)
    {
        sPtr=_sPtr;
        sSize=_sSize;
    }
    //Process
    void Execute()
    {
       for (int i = 0; i < sSize; i++)
       {
            sPtr[i]->draw();
       }
    }

};



int main()
{
    initgraph();
    MyLine larr[4]={MyLine(250,200,200,400,4),MyLine (350,200,400,400,4),MyLine (280,500,280,540,4), MyLine(320,500,320,540,4)};
    Rect rarr[1]={Rect (150, 520, 450, 620, 0)};
    MyCircle carr[2]={MyCircle(300,200,100,0),MyCircle(300,400,200,0)};
    MyTriangle tarr[1] = { MyTriangle(380, 540, 330, 600, 420, 600, 4) };


    Shape* sPtrArr[8]={larr,&larr[1],&larr[2],&larr[3],rarr,carr,&carr[1],tarr};

    Picture p1;

    p1.SetShapes(sPtrArr,8);

    p1.Execute();

    p1.SetShapes(NULL,0);
    return 0;
}
