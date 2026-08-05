設問4


Optionalクラスを利用している。Optionalのインスタンスが空であったときに任意の例外をスローするOptionalクラスのメソッドとして、正しいものを選べ（１つ）



A. getメソッド


B. orElseGetメソッド


C. orElseThrowメソッド


D. getThrowメソッド





#orElseThrow
Optional が 空（empty）だったときに任意の例外をスローするメソッドは、orElseThrow() 　　
空の場合に 任意の例外を Supplier で指定して投げられる　　
`sample.orElseThrow(() -> new IllegalArgumentException());`  




