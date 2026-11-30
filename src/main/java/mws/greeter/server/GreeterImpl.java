package mws.greeter.server;

import io.grpc.stub.StreamObserver;
import mws.greeter.v1.GreeterGrpc;
import mws.greeter.v1.HelloResponse;
import mws.greeter.v1.HelloRequest;

public class GreeterImpl extends GreeterGrpc.GreeterImplBase {

    @Override
    public void sayHello(HelloRequest request,
                         StreamObserver<HelloResponse> responseObserver) {
        var name = request.getName();
        var response = HelloResponse.newBuilder()
                .setMessage(String.format("Hello, %s!", name))
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

}
