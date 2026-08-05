設問4

sampleモジュールは、com.sampleパッケージを公開し、testモジュールを利用している。module-info.javaの設定として、正しいものを選べ（１つ）




A. module sample {

    exports test;
    requires com.sample;

   }
   
B. module sample {

    export com.sample;
    require test;

   }
   
C. module sample {

    requires com.sample;
    requires test;

   }
   
D. module sample {

    exports com.sample;
    requires test;

   }
   
           
      
   