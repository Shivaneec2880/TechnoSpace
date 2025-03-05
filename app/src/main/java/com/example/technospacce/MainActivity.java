package com.example.technospacce;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private boolean isProfileFragment = false; // Track if profile is active

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set up the top toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Initialize BottomNavigationView
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigation);

        // Set listener for bottom navigation items
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selectedFragment = null;

                if (item.getItemId() == R.id.navigation_home) {
                    selectedFragment = new home();
                    isProfileFragment = false;
                } else if (item.getItemId() == R.id.navigation_profile) {
                    selectedFragment = new profile();
                    isProfileFragment = true; // Mark profile as active
                } else if (item.getItemId() == R.id.navigation_relation) {
                    selectedFragment = new relation();
                    isProfileFragment = false;
                } else if (item.getItemId() == R.id.navigation_members) {
                    selectedFragment = new MembersFragment();
                    isProfileFragment = false;
                } else if (item.getItemId() == R.id.navigation_requests) {
                    Intent intent = new Intent(MainActivity.this, RequestDetailActivity.class);
                    startActivity(intent);
                    return true;
                }

                // If a fragment is selected, replace the current fragment
                if (selectedFragment != null) {
                    loadFragment(selectedFragment);
                    invalidateOptionsMenu(); // Refresh the menu
                }
                return true;
            }
        });

        // Load default fragment
        loadFragment(new home());
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        if (isProfileFragment) {
            menu.clear();
            getMenuInflater().inflate(R.menu.menu_my_profile, menu); // Load profile menu
        }
        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.clear();
        if (isProfileFragment) {
            getMenuInflater().inflate(R.menu.menu_my_profile, menu);
        } else {
            getMenuInflater().inflate(R.menu.main_menu, menu);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_settings) {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.menu_edit_profile) {
            loadFragment(new edit_profile());
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.contentFrame, fragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }
}