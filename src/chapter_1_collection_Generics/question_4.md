設問4.

Aクラスを継承したBクラスがあるとき、ジェネリクスの型パラメータとして使用できるものを選びなさい（１つ）


A. Item<A> a = new Item<B>();


B. Item<A> a = new Item<A>();


C. Item<Object> a = new Item<A>();


D. Item<Object> a = new Item<B>():


#ポイント
**Java のジェネリクスは 非変（invariant）**  

・Item<B> は Item<A> のサブタイプではない  
・（B が A を継承していても、ジェネリクスでは別物）  
・A extends B でもItem<A> は Item<B> のサブタイプにならない  

**代入可能なのは型パラメータが完全一致する場合のみ**  
Item<A> ← Item<A>  
Item<Object> ← Item<Object>  


```
1. 親クラス型 ← 子クラスのインスタンス：OK（代入可能）  
2. 子クラス型 ← 親クラスのインスタンス：NG（代入不可）  
3. インタフェース型 ← 実装クラスのインスタンス：OK  
4. 実装クラス型 ← インタフェース型のインスタンス：NG  
```
