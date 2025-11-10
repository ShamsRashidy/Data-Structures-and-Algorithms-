#include <iostream> 
using namespace std; 


int main(){
    int size; 

    cout << "Enter the sise of array"; 
    cin >> size;
    int a[size];
    
    for(int i = 0; i < size; ++){
        cout << "Enter the element" << 1 + i << endl; 
        cin >> a[i]; 
    }

    int first = a[0]; 
    for(int i = 0; i < size; i++){
        if(first < a[i]){
            first = a[i]; 
        }
    }
    cout << "The first larg number is : " << first << endl; 

    int second = a[i]; 
    for(int i = 0; i < size; i++){
        if(second < a[i] && second < first){
            second= a[i]; 
        }
    }

    cout << "the first large number is " << second << endl; 
    return 0; 
}