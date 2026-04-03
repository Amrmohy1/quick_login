package com.example.quicklogin

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

private lateinit var emailEt: EditText
private lateinit var  passwordEt: EditText
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
         emailEt=findViewById(R.id.email_et)
        passwordEt=findViewById<EditText>(R.id.pass_et)
        val loginBtn=findViewById<Button>(R.id.login_btn)
        val rememberCB=findViewById<CheckBox>(R.id.remember_credentials_cb)

        loginBtn.setOnClickListener {
            val email=emailEt.text.toString()
            val password =passwordEt.text.toString()
           if (rememberCB.isChecked){
               //save data
               saveData(email,password)
           }else{
               //delete data
               deleteData()
           }
        }
        readData()
    }

    private fun readData() {
        lifecycleScope.launch {
            val retrievedData =datastore.data.first()
            val saveEmail=retrievedData[UserPreferences.EMAIL_KEY]
            val savePassword=retrievedData[UserPreferences.PASSWORD_KEY]
            emailEt.setText(saveEmail)
            passwordEt.setText(savePassword)
            //operator overloading
            //   retrievedData.get(UserPreferences.EMAIL_KEY)
        }
    }

    private fun deleteData() {
        lifecycleScope.launch {
            datastore.edit {
                it.clear()
            }
        }
    }

    private fun saveData(email: String, password: String) {
        lifecycleScope.launch {
            datastore.edit {prefs->
                prefs[UserPreferences.EMAIL_KEY]=email
                prefs[UserPreferences.PASSWORD_KEY]=password
                //operator overloading
                      //             key              value
             //   prefs.set(UserPreferences.EMAIL_KEY,email)
            }
        }
    }


}