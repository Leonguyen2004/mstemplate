package code;

import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class Template {
    public static void main(String[] args) {
        String studentCode = "B22DCCN508";
        String questionAlias = "67vAms00";
        String svIp = "36.50.135.242";
        int port = 2240;

        ManagedChannel channel = ManagedChannelBuilder.forAddress(svIp, port)
                .usePlaintext()
                .build();

        try {
            TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);

            //a
            TypedJudgeRequest request = TypedJudgeRequest.newBuilder()
                    .setStudentCode(studentCode)
                    .setQuestionAlias(questionAlias)
                    .build();
            TypedJudgeResponse response = stub.requestTyped(request);
            String requestId = response.getRequestId();
            System.out.println("Response: " + response);

            //b
            //xem proto, Khai bao bien data de hung du lieu
            // ....Data data = response.get...
            //Tao danh sach chua du lieu nam trong data
            // List<Kieu du lieu cua 1 phan tu> list = data.get...List


            //c


            TypedSubmitRequest submitRequest = TypedSubmitRequest.newBuilder()
                    .setStudentCode(studentCode)
                    .setQuestionAlias(questionAlias)
                    .setRequestId(requestId)
                    .build();
            TypedSubmitResponse submitResponse = stub.submitTyped(submitRequest);
            System.out.println("SubmitResponse: " + submitResponse.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

