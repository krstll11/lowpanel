package com.example.myapplication;

import android.app.AlertDialog;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link svFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class svFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public svFragment() {

    }


    // TODO: Rename and change types and number of parameters
    public static svFragment newInstance(String param1, String param2) {
        svFragment fragment = new svFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sv, container, false);
        EditText emailInput = view.findViewById(R.id.editTextText4);
        EditText userDataInput = view.findViewById(R.id.editTextText5);
        View submitBtn = view.findViewById(R.id.button);

        submitBtn.setOnClickListener(v -> {
            String formData = "ФИО: " + emailInput.getText().toString() + "\n" +
                    "Email: " + userDataInput.getText().toString();


            new AlertDialog.Builder(requireContext())
                    .setTitle("Заявка отправлена")
                    .setMessage("Спасибо за вашу заявку! Мы свяжемся с вами в ближайшее время.\n\n" + formData)
                    .setPositiveButton("OK", null)
                    .show();
        });

        return view;
    }
}