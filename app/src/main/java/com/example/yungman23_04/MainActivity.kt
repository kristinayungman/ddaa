package com.example.yungman23_04

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
  fun go_calk(view: View){
      val login=findViewById<EditText>(R.id.log).text.toString().trim()
      val password=findViewById<EditText>(R.id.pass).text.toString().trim()
      if(login.isEmpty()){
          Snackbar.make(view,"dfgjifdg",Snackbar.LENGTH_SHORT).show()
      }
      if(password.isEmpty()){
          Snackbar.make(view,"jgjhg",Snackbar.LENGTH_SHORT).show()
      }
      else{
          val pref = this.getSharedPreferences("my_pref", MODE_PRIVATE)
          pref.edit()
              .putString("key_log",login)
              .putString("key_pass",password)
              .apply()
          val init=Intent(this,RaschetActivity::class.java)
          startActivity(init)
          finish()
      }

  }













//    fun go_calk(view: View)
//    {
//        // 1. Получаем данные
//        val login = findViewById<EditText>(R.id.log).text.toString().trim()
//        val password = findViewById<EditText>(R.id.pass).text.toString().trim()
//
//        // 2. Проверка на пустоту (исправлена опечатка pssword -> password)
//        if (login.isEmpty()) {
//            Snackbar.make(view, "Введите логин!", Snackbar.LENGTH_LONG).show()
//            return
//        }
//        if (password.isEmpty()) { // ИСПРАВЛЕНО: было pssword
//            Snackbar.make(view, "Введите пароль", Snackbar.LENGTH_LONG).show()
//            return
//        }
//
//        // 3. Работа с SharedPreferences
//        val prefs = this.getSharedPreferences("myPref", MODE_PRIVATE)
//        val savedLogin = prefs.getString("key_log", "")
//        val savedPass = prefs.getString("key_pass", "")
//
//        // Если это ПЕРВЫЙ вход (данных нет)
//        if (savedLogin.isNullOrEmpty() && savedPass.isNullOrEmpty()) {
//            // СОХРАНЯЕМ введенные данные, а не очищаем их!
//            prefs.edit()
//                .putString("key_log", login)
//                .putString("key_pass", password)
//                .apply()
//
//            Snackbar.make(view, "Регистрация успешна!", Snackbar.LENGTH_LONG).show()
//
//            // Переход
//            val intent = Intent(this, RaschetActivity::class.java)
//            startActivity(intent)
//            finish() // Завершаем текущую активность
//        }
//        // Если данные есть, проверяем совпадение
//        else {
//            if (savedLogin == login && savedPass == password) {
//                Snackbar.make(view, "Вход выполнен", Snackbar.LENGTH_LONG).show()
//
//                val intent = Intent(this, RaschetActivity::class.java)
//                startActivity(intent)
//                finish()
//            } else {
//                Snackbar.make(view, "Неверный логин или пароль", Snackbar.LENGTH_LONG).show()
//                return
//            }
//        }
//    }
}