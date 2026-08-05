設問5


次のプログラムを実行し、「ok」と表示したい。11行目の「insert code here」に入るコードとして、正しいものを選べ（１つ）


□コード1

```
package chapter_2_Lamda_FunctionalInterface;

import java.util.Arrays;
import java.util.List;

public class No5 {
	
	public static void main(String[] args) {
		List<No5Sample> list = Arrays.asList(new No5Sample(10),new No5Sample(20), new No5Sample(30));
		/*insert code here*/
		if(x.test(new No5Sample(20))) {
			System.out.println("ok");
		}
	}
}
```


□コード2

```
package chapter_2_Lamda_FunctionalInterface;

class No5Sample {
	private int num;

	public No5Sample(int num) {
		this.num = num;
	}

	public boolean equals(Object obj) {
		if (obj instanceof No5Sample == false) {
			return false;
		}

		if (this.num == ((No5Sample) obj).num) {
			return true;
		}
		return false;

	}
}

```


A. Predicate<No5Sample> x = s -> list.contains(s);


B. Supplier<No5Sample> x = s ->  list.contains(s);


C. Consumer<No5Sample> x = s ->  list.contains(s);


D. Function<No5Sample> x = s ->  list.contains(s);



#解説

if(x.test(new No5Sample(20))) と書かれているので、  
x は **test(T t) を持つ関数型インタフェース＝Predicate<T>** でなければならない。  

さらに、list.contains(s) は boolean を返すので、  
**Predicate の戻り値（boolean）**と一致する。  

