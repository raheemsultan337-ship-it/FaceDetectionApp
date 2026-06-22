    package com.example.facedectectionapp;

    import android.view.LayoutInflater;
    import android.view.View;
    import android.view.ViewGroup;
    import android.widget.TextView;
    import androidx.recyclerview.widget.RecyclerView;
    import java.util.List;

    public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.AttendanceViewHolder> {

        private List<AttendanceRecord> attendanceList;

        public AttendanceAdapter(List<AttendanceRecord> attendanceList) {
            this.attendanceList = attendanceList;
        }

        @Override
        public AttendanceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View itemView = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_attendance, parent, false);
            return new AttendanceViewHolder(itemView);
        }

        @Override
        public void onBindViewHolder(AttendanceViewHolder holder, int position) {
            AttendanceRecord record = attendanceList.get(position);
            holder.studentName.setText(record.getStudentName());
            holder.regNumber.setText(record.getRegNumber());
            holder.attendanceStatus.setText(record.isPresent() ? "Present" : "Absent");
        }

        @Override
        public int getItemCount() {
            return attendanceList.size();
        }

        public static class AttendanceViewHolder extends RecyclerView.ViewHolder {
            public TextView studentName, regNumber, attendanceStatus;

            public AttendanceViewHolder(View view) {
                super(view);
                studentName = view.findViewById(R.id.studentName);
                regNumber = view.findViewById(R.id.regNumber);
                attendanceStatus = view.findViewById(R.id.attendanceStatus);
            }
        }
    }

