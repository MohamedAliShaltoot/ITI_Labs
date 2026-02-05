#include <iostream>
#include "graphics.h"
using namespace std;


class Point {
private:
    int x;
    int y;
public:
    void SetX(int _x){x=_x;}
    int GetX(){return x;}
    void SetY(int _y){y=_y;}
    int GetY(){return y;}
    Point() { x=y=0; cout<<"point def ctor"<<endl; }
    Point(int _x,int _y) { x=_x;y=_y; cout<<"point 2p ctor"<<endl; }

    Point(const Point& old) { x=old.x; y=old.y; cout<<"point cctor"<<endl; }
    ~Point(){cout<<"point dest"<<endl;}
};

class MyLine {
private:
    Point start;
    Point end;
    int myColor;
public:
    void SetStart(Point _start) { start=_start; }
    Point GetStart() { return start; }
    void SetEnd(Point _end) { end=_end; }
    Point GetEnd() { return end; }
    void SetMyColor(int _mycolor){myColor=_mycolor;}
    int GetMyColor(){return myColor;}
    MyLine() { myColor=0; cout<<"Line def ctor"<<endl; }
    MyLine(int x1,int y1,int x2,int y2,int _color) : start(x1,y1), end(x2,y2) { myColor=_color; cout<<"Line 5p ctor"<<endl; }
    ~MyLine(){}
    MyLine(const MyLine& old) { start=old.start; end=old.end; myColor=old.myColor; }
    void Draw() { setcolor(myColor); line(start.GetX(),start.GetY(),end.GetX(),end.GetY()); }
};

class Rect {
private:
    Point ul;
    Point lr;
    int myColor;
public:
    Rect() { myColor=0; cout<<"Rect def ctor"<<endl; }
    Rect(int x1,int y1,int x2,int y2,int _color) :ul(x1,y1),lr(x2,y2) { myColor=_color; cout<<"Rect 5p ctor"<<endl; }
    ~Rect(){}
    Rect(Rect& old){}
    void Draw() { setcolor(myColor); rectangle(ul.GetX(),ul.GetY(),lr.GetX(),lr.GetY()); }
};

class MyCircle {
private:
    int radius;
    Point center;
    int myColor;
public:
    MyCircle() { myColor=0; cout<<"MyCircle def ctor"<<endl; }
    MyCircle(int _x, int _y, int _radius, int _color) : center(_x, _y) { radius=_radius; myColor=_color; cout<<"MyCircle 4p ctor"<<endl; }
    ~MyCircle(){}
    void Draw() { setcolor(myColor); circle(center.GetX(), center.GetY(), radius); }
};

class MyTri {
private:
    Point p1;
    Point p2;
    Point p3;
    int myColor;
public:
    MyTri() { myColor=0; cout<<"MyTri def ctor"<<endl; }
    MyTri(int x1, int y1, int x2, int y2, int x3, int y3, int _color) : p1(x1,y1), p2(x2,y2), p3(x3,y3) { myColor=_color; cout<<"MyTri 7p ctor"<<endl; }
    ~MyTri(){}
    void Draw() { setcolor(myColor); line(p1.GetX(), p1.GetY(), p2.GetX(), p2.GetY()); line(p2.GetX(), p2.GetY(), p3.GetX(), p3.GetY()); line(p3.GetX(), p3.GetY(), p1.GetX(), p1.GetY()); }
};

int main() {

    initgraph();

    MyCircle bigCircle(300, 300, 130, 2);
    bigCircle.Draw();

    MyCircle smallCircle(300, 206, 50, 1);
    smallCircle.Draw();

    MyLine line1(300, 180, 220, 300, 2);
    MyLine line2(300, 180, 380, 300, 4);
    line1.Draw();
    line2.Draw();

    Rect rect(200, 350, 400, 450, 5);

    MyTri tri(360, 390, 390, 390, 375, 360, 6);
    tri.Draw();


    return 0;
}


