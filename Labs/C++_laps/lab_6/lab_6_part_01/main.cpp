
#include <iostream>

using namespace std;

class Complex
{
    private:
    int real;
    int img;
    public:
    void SetReal(int _real)
    {
        real=_real;
    }
    int GetReal() const
    {
        return real;
    }
    void SetImg(int _img)
    {
        img=_img;
    }
    int GetImg() const
    {
        return img;
    }
   // void Print()
   // {
    //    cout<<this->real <<"+"<<img <<"i"<<endl;
   // }
void Print()
{
    if (real == 0 && img == 0)
    {
        cout << "0" << endl;
}
    else if (real == 0)
    {
        if (img == 1)
            cout << "i" << endl;
        else if (img == -1)
            cout << "-i" << endl;
        else
            cout << img << "i" << endl;
}
    else if (img == 0)
    {
        cout << real << endl;
}
    else
    {
        cout << real;
        if (img == 1)
            cout << "+i" << endl;
        else if (img == -1)
            cout << "-i" << endl;
        else if (img> 0)
            cout << "+" << img << "i" << endl;
        else
            cout << img << "i" << endl;
}
}


    Complex Add(const Complex& right) const
    {
        Complex result;

        result.real= (*this).real +right.real;
        result.img=img+right.img;
        return result;
    }
    //
};

Complex AddComplex(const Complex& left,const Complex& right)
{
    Complex result;

    int r=left.GetReal()+right.GetReal();
    int i=left.GetImg()+right.GetImg();
    result.SetReal(r);
    result.SetImg(i);
    return result;
}
//

int main()
{
    Complex c1,c2,c3;
  int tmp1;
    cout<<"Enter real #1\n";
    cin>>tmp1;
    c1.SetReal(tmp1);
    cout<<"Enter img #1\n";
    cin>>tmp1;
    c1.SetImg(tmp1);


    int tmp2;
    cout<<"Enter real #2\n";
    cin>>tmp2;
    c2.SetReal(tmp2);
    cout<<"Enter img #2\n";
    cin>>tmp2;
    c2.SetImg(tmp2);



    c3=AddComplex(c1,c2);


cout<<"Complex #1 : ";
    c1.Print();
     cout<<"Complex #2 : ";
    c2.Print();
     cout<<endl;

    cout<<"Result : ";

    c3.Print();
    return 0;
}
