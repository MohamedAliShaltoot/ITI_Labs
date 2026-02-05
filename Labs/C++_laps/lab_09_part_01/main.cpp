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
};
class Point :public Shape{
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
        MyLine(){myColor=0;/* cout<<"MyLine default ctor"<<endl;*/}
        MyLine(int x1, int y1, int x2, int y2, int _myColor) : Shape(_myColor){
            start.setX(x1);start.setY(y1);
            end.setX(x2);end.setY(y2);
          //  myColor = _myColor;
//            cout<<"MyLine params ctor"<<endl;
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
    MyLine *lPtr;
    int lSize;

    Rect *rPtr;
    int rSize;

    MyTriangle *tPtr;
    int tSize;

    MyCircle *cPtr;
    int cSize;

    public:
    Picture()
    {
        lPtr=NULL;
        lSize=0;

        rPtr=NULL;
        rSize=0;

        tPtr=NULL;
        tSize=0;

        cPtr=NULL;
        cSize=0;
    }
    //set relationship
    void SetLines(MyLine* _lPtr,int _lSize)
    {
        lPtr=_lPtr;
        lSize=_lSize;
    }
     void SetRects(Rect* _rPtr,int _rSize)
    {
        rPtr=_rPtr;
        rSize=_rSize;
    }
     void SetCircles(MyCircle* _cPtr,int _cSize)
    {
        cPtr=_cPtr;
        cSize=_cSize;
    }

     void SetTriangle(MyTriangle* _tPtr,int _tSize)
    {
        tPtr=_tPtr;
        tSize=_tSize;
    }

    //Process
    void Execute()
    {
        for (int i = 0; i < lSize; i++)
        {
            lPtr[i].draw();
        }

        for (int i = 0; i < rSize; i++)
        {
            rPtr[i].draw();
        }
         for (int i = 0; i < cSize; i++)
        {
            cPtr[i].draw();
        }
         for (int i = 0; i < tSize; i++)
        {
            tPtr[i].draw();
        }


    }

};



int main()
{
    initgraph();
    MyLine larr[4]={MyLine(250,200,200,400,4),MyLine (350,200,400,400,4),MyLine (280,500,280,540,4), MyLine(320,500,320,540,4)};
    Rect rarr[1]={Rect (150, 520, 450, 620, 0)};
    MyCircle carr[2]={MyCircle(300,200,100,0),MyCircle(300,400,200,0)};
    MyTriangle t1(380, 540, 330, 600, 420, 600, 4);
    Picture p1;


    ///set relationship
    p1.SetLines(larr,4);
    p1.SetRects(rarr,1);
    p1.SetCircles(carr,2);
    p1.SetTriangle(&t1,1);
    //process
    p1.Execute();

    ///Remove relationship
    p1.SetLines(NULL,0);
    p1.SetRects(NULL,0);
    p1.SetCircles(NULL,0);
    p1.SetTriangle(NULL,0);

   // MyCircle c1(300,200,100,0), c2(300,400,200,0);
   // MyLine l1(250,200,200,400,4), l2(350,200,400,400,4);
   // Rect r1(150, 520, 450, 620, 0);
   // MyTriangle t1(380, 540, 330, 600, 420, 600, 4);
   // MyLine l3(280,500,280,540,4), l4(320,500,320,540,4);

   /*
    c1.draw();
    c2.draw();
    l3.draw();
    l4.draw();
    l1.draw();
    l2.draw();
    r1.draw();
    t1.draw();
*/
    return 0;
}
