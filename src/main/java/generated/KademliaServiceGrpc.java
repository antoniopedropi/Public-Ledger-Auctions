package generated;

import static io.grpc.MethodDescriptor.generateFullMethodName;
import static io.grpc.stub.ClientCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ClientCalls.asyncClientStreamingCall;
import static io.grpc.stub.ClientCalls.asyncServerStreamingCall;
import static io.grpc.stub.ClientCalls.asyncUnaryCall;
import static io.grpc.stub.ClientCalls.blockingServerStreamingCall;
import static io.grpc.stub.ClientCalls.blockingUnaryCall;
import static io.grpc.stub.ClientCalls.futureUnaryCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall;
import static io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.15.0)",
    comments = "Source: kademlia.proto")
public final class KademliaServiceGrpc {

  private KademliaServiceGrpc() {}

  public static final String SERVICE_NAME = "proto.KademliaService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<generated.Kademlia.PeerInfo,
      generated.Kademlia.PeerInfo> getPingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Ping",
      requestType = generated.Kademlia.PeerInfo.class,
      responseType = generated.Kademlia.PeerInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<generated.Kademlia.PeerInfo,
      generated.Kademlia.PeerInfo> getPingMethod() {
    io.grpc.MethodDescriptor<generated.Kademlia.PeerInfo, generated.Kademlia.PeerInfo> getPingMethod;
    if ((getPingMethod = KademliaServiceGrpc.getPingMethod) == null) {
      synchronized (KademliaServiceGrpc.class) {
        if ((getPingMethod = KademliaServiceGrpc.getPingMethod) == null) {
          KademliaServiceGrpc.getPingMethod = getPingMethod = 
              io.grpc.MethodDescriptor.<generated.Kademlia.PeerInfo, generated.Kademlia.PeerInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "proto.KademliaService", "Ping"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  generated.Kademlia.PeerInfo.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  generated.Kademlia.PeerInfo.getDefaultInstance()))
                  .setSchemaDescriptor(new KademliaServiceMethodDescriptorSupplier("Ping"))
                  .build();
          }
        }
     }
     return getPingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<generated.Kademlia.NodeID,
      generated.Kademlia.PeerList> getFindNodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FindNode",
      requestType = generated.Kademlia.NodeID.class,
      responseType = generated.Kademlia.PeerList.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<generated.Kademlia.NodeID,
      generated.Kademlia.PeerList> getFindNodeMethod() {
    io.grpc.MethodDescriptor<generated.Kademlia.NodeID, generated.Kademlia.PeerList> getFindNodeMethod;
    if ((getFindNodeMethod = KademliaServiceGrpc.getFindNodeMethod) == null) {
      synchronized (KademliaServiceGrpc.class) {
        if ((getFindNodeMethod = KademliaServiceGrpc.getFindNodeMethod) == null) {
          KademliaServiceGrpc.getFindNodeMethod = getFindNodeMethod = 
              io.grpc.MethodDescriptor.<generated.Kademlia.NodeID, generated.Kademlia.PeerList>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "proto.KademliaService", "FindNode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  generated.Kademlia.NodeID.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  generated.Kademlia.PeerList.getDefaultInstance()))
                  .setSchemaDescriptor(new KademliaServiceMethodDescriptorSupplier("FindNode"))
                  .build();
          }
        }
     }
     return getFindNodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<generated.Kademlia.StoreRequest,
      generated.Kademlia.StoreResponse> getStoreMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "store",
      requestType = generated.Kademlia.StoreRequest.class,
      responseType = generated.Kademlia.StoreResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<generated.Kademlia.StoreRequest,
      generated.Kademlia.StoreResponse> getStoreMethod() {
    io.grpc.MethodDescriptor<generated.Kademlia.StoreRequest, generated.Kademlia.StoreResponse> getStoreMethod;
    if ((getStoreMethod = KademliaServiceGrpc.getStoreMethod) == null) {
      synchronized (KademliaServiceGrpc.class) {
        if ((getStoreMethod = KademliaServiceGrpc.getStoreMethod) == null) {
          KademliaServiceGrpc.getStoreMethod = getStoreMethod = 
              io.grpc.MethodDescriptor.<generated.Kademlia.StoreRequest, generated.Kademlia.StoreResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "proto.KademliaService", "store"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  generated.Kademlia.StoreRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  generated.Kademlia.StoreResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new KademliaServiceMethodDescriptorSupplier("store"))
                  .build();
          }
        }
     }
     return getStoreMethod;
  }

  private static volatile io.grpc.MethodDescriptor<generated.Kademlia.findValueRequest,
      generated.Kademlia.findValueResponse> getFindValueMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "findValue",
      requestType = generated.Kademlia.findValueRequest.class,
      responseType = generated.Kademlia.findValueResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<generated.Kademlia.findValueRequest,
      generated.Kademlia.findValueResponse> getFindValueMethod() {
    io.grpc.MethodDescriptor<generated.Kademlia.findValueRequest, generated.Kademlia.findValueResponse> getFindValueMethod;
    if ((getFindValueMethod = KademliaServiceGrpc.getFindValueMethod) == null) {
      synchronized (KademliaServiceGrpc.class) {
        if ((getFindValueMethod = KademliaServiceGrpc.getFindValueMethod) == null) {
          KademliaServiceGrpc.getFindValueMethod = getFindValueMethod = 
              io.grpc.MethodDescriptor.<generated.Kademlia.findValueRequest, generated.Kademlia.findValueResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "proto.KademliaService", "findValue"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  generated.Kademlia.findValueRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  generated.Kademlia.findValueResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new KademliaServiceMethodDescriptorSupplier("findValue"))
                  .build();
          }
        }
     }
     return getFindValueMethod;
  }

  private static volatile io.grpc.MethodDescriptor<generated.Kademlia.PeerInfo,
      generated.Kademlia.getResponse> getGetStorageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getStorage",
      requestType = generated.Kademlia.PeerInfo.class,
      responseType = generated.Kademlia.getResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<generated.Kademlia.PeerInfo,
      generated.Kademlia.getResponse> getGetStorageMethod() {
    io.grpc.MethodDescriptor<generated.Kademlia.PeerInfo, generated.Kademlia.getResponse> getGetStorageMethod;
    if ((getGetStorageMethod = KademliaServiceGrpc.getGetStorageMethod) == null) {
      synchronized (KademliaServiceGrpc.class) {
        if ((getGetStorageMethod = KademliaServiceGrpc.getGetStorageMethod) == null) {
          KademliaServiceGrpc.getGetStorageMethod = getGetStorageMethod = 
              io.grpc.MethodDescriptor.<generated.Kademlia.PeerInfo, generated.Kademlia.getResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(
                  "proto.KademliaService", "getStorage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  generated.Kademlia.PeerInfo.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  generated.Kademlia.getResponse.getDefaultInstance()))
                  .setSchemaDescriptor(new KademliaServiceMethodDescriptorSupplier("getStorage"))
                  .build();
          }
        }
     }
     return getGetStorageMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KademliaServiceStub newStub(io.grpc.Channel channel) {
    return new KademliaServiceStub(channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KademliaServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    return new KademliaServiceBlockingStub(channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KademliaServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    return new KademliaServiceFutureStub(channel);
  }

  /**
   */
  public static abstract class KademliaServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void ping(generated.Kademlia.PeerInfo request,
        io.grpc.stub.StreamObserver<generated.Kademlia.PeerInfo> responseObserver) {
      asyncUnimplementedUnaryCall(getPingMethod(), responseObserver);
    }

    /**
     */
    public void findNode(generated.Kademlia.NodeID request,
        io.grpc.stub.StreamObserver<generated.Kademlia.PeerList> responseObserver) {
      asyncUnimplementedUnaryCall(getFindNodeMethod(), responseObserver);
    }

    /**
     */
    public void store(generated.Kademlia.StoreRequest request,
        io.grpc.stub.StreamObserver<generated.Kademlia.StoreResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getStoreMethod(), responseObserver);
    }

    /**
     */
    public void findValue(generated.Kademlia.findValueRequest request,
        io.grpc.stub.StreamObserver<generated.Kademlia.findValueResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getFindValueMethod(), responseObserver);
    }

    /**
     */
    public void getStorage(generated.Kademlia.PeerInfo request,
        io.grpc.stub.StreamObserver<generated.Kademlia.getResponse> responseObserver) {
      asyncUnimplementedUnaryCall(getGetStorageMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getPingMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                generated.Kademlia.PeerInfo,
                generated.Kademlia.PeerInfo>(
                  this, METHODID_PING)))
          .addMethod(
            getFindNodeMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                generated.Kademlia.NodeID,
                generated.Kademlia.PeerList>(
                  this, METHODID_FIND_NODE)))
          .addMethod(
            getStoreMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                generated.Kademlia.StoreRequest,
                generated.Kademlia.StoreResponse>(
                  this, METHODID_STORE)))
          .addMethod(
            getFindValueMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                generated.Kademlia.findValueRequest,
                generated.Kademlia.findValueResponse>(
                  this, METHODID_FIND_VALUE)))
          .addMethod(
            getGetStorageMethod(),
            asyncUnaryCall(
              new MethodHandlers<
                generated.Kademlia.PeerInfo,
                generated.Kademlia.getResponse>(
                  this, METHODID_GET_STORAGE)))
          .build();
    }
  }

  /**
   */
  public static final class KademliaServiceStub extends io.grpc.stub.AbstractStub<KademliaServiceStub> {
    private KademliaServiceStub(io.grpc.Channel channel) {
      super(channel);
    }

    private KademliaServiceStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KademliaServiceStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new KademliaServiceStub(channel, callOptions);
    }

    /**
     */
    public void ping(generated.Kademlia.PeerInfo request,
        io.grpc.stub.StreamObserver<generated.Kademlia.PeerInfo> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getPingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findNode(generated.Kademlia.NodeID request,
        io.grpc.stub.StreamObserver<generated.Kademlia.PeerList> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindNodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void store(generated.Kademlia.StoreRequest request,
        io.grpc.stub.StreamObserver<generated.Kademlia.StoreResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getStoreMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void findValue(generated.Kademlia.findValueRequest request,
        io.grpc.stub.StreamObserver<generated.Kademlia.findValueResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getFindValueMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getStorage(generated.Kademlia.PeerInfo request,
        io.grpc.stub.StreamObserver<generated.Kademlia.getResponse> responseObserver) {
      asyncUnaryCall(
          getChannel().newCall(getGetStorageMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class KademliaServiceBlockingStub extends io.grpc.stub.AbstractStub<KademliaServiceBlockingStub> {
    private KademliaServiceBlockingStub(io.grpc.Channel channel) {
      super(channel);
    }

    private KademliaServiceBlockingStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KademliaServiceBlockingStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new KademliaServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public generated.Kademlia.PeerInfo ping(generated.Kademlia.PeerInfo request) {
      return blockingUnaryCall(
          getChannel(), getPingMethod(), getCallOptions(), request);
    }

    /**
     */
    public generated.Kademlia.PeerList findNode(generated.Kademlia.NodeID request) {
      return blockingUnaryCall(
          getChannel(), getFindNodeMethod(), getCallOptions(), request);
    }

    /**
     */
    public generated.Kademlia.StoreResponse store(generated.Kademlia.StoreRequest request) {
      return blockingUnaryCall(
          getChannel(), getStoreMethod(), getCallOptions(), request);
    }

    /**
     */
    public generated.Kademlia.findValueResponse findValue(generated.Kademlia.findValueRequest request) {
      return blockingUnaryCall(
          getChannel(), getFindValueMethod(), getCallOptions(), request);
    }

    /**
     */
    public generated.Kademlia.getResponse getStorage(generated.Kademlia.PeerInfo request) {
      return blockingUnaryCall(
          getChannel(), getGetStorageMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class KademliaServiceFutureStub extends io.grpc.stub.AbstractStub<KademliaServiceFutureStub> {
    private KademliaServiceFutureStub(io.grpc.Channel channel) {
      super(channel);
    }

    private KademliaServiceFutureStub(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KademliaServiceFutureStub build(io.grpc.Channel channel,
        io.grpc.CallOptions callOptions) {
      return new KademliaServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<generated.Kademlia.PeerInfo> ping(
        generated.Kademlia.PeerInfo request) {
      return futureUnaryCall(
          getChannel().newCall(getPingMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<generated.Kademlia.PeerList> findNode(
        generated.Kademlia.NodeID request) {
      return futureUnaryCall(
          getChannel().newCall(getFindNodeMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<generated.Kademlia.StoreResponse> store(
        generated.Kademlia.StoreRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getStoreMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<generated.Kademlia.findValueResponse> findValue(
        generated.Kademlia.findValueRequest request) {
      return futureUnaryCall(
          getChannel().newCall(getFindValueMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<generated.Kademlia.getResponse> getStorage(
        generated.Kademlia.PeerInfo request) {
      return futureUnaryCall(
          getChannel().newCall(getGetStorageMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PING = 0;
  private static final int METHODID_FIND_NODE = 1;
  private static final int METHODID_STORE = 2;
  private static final int METHODID_FIND_VALUE = 3;
  private static final int METHODID_GET_STORAGE = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final KademliaServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(KademliaServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PING:
          serviceImpl.ping((generated.Kademlia.PeerInfo) request,
              (io.grpc.stub.StreamObserver<generated.Kademlia.PeerInfo>) responseObserver);
          break;
        case METHODID_FIND_NODE:
          serviceImpl.findNode((generated.Kademlia.NodeID) request,
              (io.grpc.stub.StreamObserver<generated.Kademlia.PeerList>) responseObserver);
          break;
        case METHODID_STORE:
          serviceImpl.store((generated.Kademlia.StoreRequest) request,
              (io.grpc.stub.StreamObserver<generated.Kademlia.StoreResponse>) responseObserver);
          break;
        case METHODID_FIND_VALUE:
          serviceImpl.findValue((generated.Kademlia.findValueRequest) request,
              (io.grpc.stub.StreamObserver<generated.Kademlia.findValueResponse>) responseObserver);
          break;
        case METHODID_GET_STORAGE:
          serviceImpl.getStorage((generated.Kademlia.PeerInfo) request,
              (io.grpc.stub.StreamObserver<generated.Kademlia.getResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class KademliaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KademliaServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return generated.Kademlia.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KademliaService");
    }
  }

  private static final class KademliaServiceFileDescriptorSupplier
      extends KademliaServiceBaseDescriptorSupplier {
    KademliaServiceFileDescriptorSupplier() {}
  }

  private static final class KademliaServiceMethodDescriptorSupplier
      extends KademliaServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    KademliaServiceMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (KademliaServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KademliaServiceFileDescriptorSupplier())
              .addMethod(getPingMethod())
              .addMethod(getFindNodeMethod())
              .addMethod(getStoreMethod())
              .addMethod(getFindValueMethod())
              .addMethod(getGetStorageMethod())
              .build();
        }
      }
    }
    return result;
  }
}
