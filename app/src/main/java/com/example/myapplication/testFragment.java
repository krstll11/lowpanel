package com.example.myapplication;

import android.app.AlertDialog;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link testFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class testFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;


    private String question = "Что такое Android?";
    private String[] answers = {
            "Поганка",
            "Подосиновик",
            "Белый гриб",
            "Опенок"
    };
    private int correctAnswerIndex = 0; // Index of correct answer

    public testFragment() {
        // Required empty public constructor
    }


    // TODO: Rename and change types and number of parameters
    public static testFragment newInstance(String param1, String param2) {
        testFragment fragment = new testFragment();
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

        View view = inflater.inflate(R.layout.fragment_test, container, false);




        Button testButton = view.findViewById(R.id.buttonStartQuiz);
        testButton.setOnClickListener(v -> showTestDialog());

        return view;
    }

    private void showTestDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Выберите ядовитый гриб");
        builder.setSingleChoiceItems(answers, -1, (dialog, which) -> {

        });

        builder.setPositiveButton("Подтвердить", (dialog, which) -> {
            AlertDialog alertDialog = (AlertDialog) dialog;
            int selectedPosition = alertDialog.getListView().getCheckedItemPosition();

            if (selectedPosition != -1) {
                checkAnswer(selectedPosition);
            } else {
                Toast.makeText(requireContext(), "Пожалуйста, выберите ответ", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Отмена", (dialog, which) -> {
            dialog.dismiss();
        });

        builder.show();
    }

    private void checkAnswer(int selectedAnswerIndex) {
        if (selectedAnswerIndex == correctAnswerIndex) {
            Toast.makeText(requireContext(), "Правильно! Молодец!", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(requireContext(), "Неправильно. Попробуйте еще раз!", Toast.LENGTH_LONG).show();
        }
    }
}