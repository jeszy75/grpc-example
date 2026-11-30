package mws.greeter.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import mws.greeter.GreeterDefaults;
import mws.greeter.v1.GreeterGrpc;
import mws.greeter.v1.HelloResponse;
import mws.greeter.v1.HelloRequest;

import java.util.concurrent.TimeUnit;

public class GreeterClient {

    static void main() {
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(GreeterDefaults.HOST, GreeterDefaults.PORT)
                .usePlaintext()
                .build();
        try {
            GreeterGrpc.GreeterBlockingStub stub =
                    GreeterGrpc.newBlockingStub(channel);

            var request = HelloRequest.newBuilder()
                    .setName("World")
                    .build();

            HelloResponse response = stub.withDeadlineAfter(GreeterDefaults.DEADLINE_SECONDS, TimeUnit.SECONDS)
                    .sayHello(request);
            System.out.printf("Response from server: %s%n", response.getMessage());
        } catch (StatusRuntimeException e) {
            Status status = e.getStatus();
            System.err.printf("RPC failed: %s (%s)%n",
                    status.getCode(), status.getDescription());
        } finally {
            channel.shutdown();
        }
    }

}
