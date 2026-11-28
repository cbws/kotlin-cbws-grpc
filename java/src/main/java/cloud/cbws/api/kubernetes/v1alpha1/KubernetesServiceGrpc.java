package cloud.cbws.api.kubernetes.v1alpha1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Manages Kubernetes clusters, their node pools and their nodes.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class KubernetesServiceGrpc {

  private KubernetesServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "cbws.kubernetes.v1alpha1.KubernetesService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest,
      cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse> getListClustersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListClusters",
      requestType = cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest.class,
      responseType = cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest,
      cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse> getListClustersMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest, cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse> getListClustersMethod;
    if ((getListClustersMethod = KubernetesServiceGrpc.getListClustersMethod) == null) {
      synchronized (KubernetesServiceGrpc.class) {
        if ((getListClustersMethod = KubernetesServiceGrpc.getListClustersMethod) == null) {
          KubernetesServiceGrpc.getListClustersMethod = getListClustersMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest, cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListClusters"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KubernetesServiceMethodDescriptorSupplier("ListClusters"))
              .build();
        }
      }
    }
    return getListClustersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest,
      cloud.cbws.api.kubernetes.v1alpha1.Cluster> getGetClusterMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCluster",
      requestType = cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest.class,
      responseType = cloud.cbws.api.kubernetes.v1alpha1.Cluster.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest,
      cloud.cbws.api.kubernetes.v1alpha1.Cluster> getGetClusterMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest, cloud.cbws.api.kubernetes.v1alpha1.Cluster> getGetClusterMethod;
    if ((getGetClusterMethod = KubernetesServiceGrpc.getGetClusterMethod) == null) {
      synchronized (KubernetesServiceGrpc.class) {
        if ((getGetClusterMethod = KubernetesServiceGrpc.getGetClusterMethod) == null) {
          KubernetesServiceGrpc.getGetClusterMethod = getGetClusterMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest, cloud.cbws.api.kubernetes.v1alpha1.Cluster>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCluster"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.Cluster.getDefaultInstance()))
              .setSchemaDescriptor(new KubernetesServiceMethodDescriptorSupplier("GetCluster"))
              .build();
        }
      }
    }
    return getGetClusterMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest,
      com.google.longrunning.Operation> getUpdateClusterMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateCluster",
      requestType = cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest,
      com.google.longrunning.Operation> getUpdateClusterMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest, com.google.longrunning.Operation> getUpdateClusterMethod;
    if ((getUpdateClusterMethod = KubernetesServiceGrpc.getUpdateClusterMethod) == null) {
      synchronized (KubernetesServiceGrpc.class) {
        if ((getUpdateClusterMethod = KubernetesServiceGrpc.getUpdateClusterMethod) == null) {
          KubernetesServiceGrpc.getUpdateClusterMethod = getUpdateClusterMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateCluster"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new KubernetesServiceMethodDescriptorSupplier("UpdateCluster"))
              .build();
        }
      }
    }
    return getUpdateClusterMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest,
      cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse> getListNodePoolsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListNodePools",
      requestType = cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest.class,
      responseType = cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest,
      cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse> getListNodePoolsMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest, cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse> getListNodePoolsMethod;
    if ((getListNodePoolsMethod = KubernetesServiceGrpc.getListNodePoolsMethod) == null) {
      synchronized (KubernetesServiceGrpc.class) {
        if ((getListNodePoolsMethod = KubernetesServiceGrpc.getListNodePoolsMethod) == null) {
          KubernetesServiceGrpc.getListNodePoolsMethod = getListNodePoolsMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest, cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListNodePools"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KubernetesServiceMethodDescriptorSupplier("ListNodePools"))
              .build();
        }
      }
    }
    return getListNodePoolsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest,
      cloud.cbws.api.kubernetes.v1alpha1.NodePool> getGetNodePoolMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetNodePool",
      requestType = cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest.class,
      responseType = cloud.cbws.api.kubernetes.v1alpha1.NodePool.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest,
      cloud.cbws.api.kubernetes.v1alpha1.NodePool> getGetNodePoolMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest, cloud.cbws.api.kubernetes.v1alpha1.NodePool> getGetNodePoolMethod;
    if ((getGetNodePoolMethod = KubernetesServiceGrpc.getGetNodePoolMethod) == null) {
      synchronized (KubernetesServiceGrpc.class) {
        if ((getGetNodePoolMethod = KubernetesServiceGrpc.getGetNodePoolMethod) == null) {
          KubernetesServiceGrpc.getGetNodePoolMethod = getGetNodePoolMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest, cloud.cbws.api.kubernetes.v1alpha1.NodePool>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetNodePool"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.NodePool.getDefaultInstance()))
              .setSchemaDescriptor(new KubernetesServiceMethodDescriptorSupplier("GetNodePool"))
              .build();
        }
      }
    }
    return getGetNodePoolMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest,
      com.google.longrunning.Operation> getCreateNodePoolMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateNodePool",
      requestType = cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest,
      com.google.longrunning.Operation> getCreateNodePoolMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest, com.google.longrunning.Operation> getCreateNodePoolMethod;
    if ((getCreateNodePoolMethod = KubernetesServiceGrpc.getCreateNodePoolMethod) == null) {
      synchronized (KubernetesServiceGrpc.class) {
        if ((getCreateNodePoolMethod = KubernetesServiceGrpc.getCreateNodePoolMethod) == null) {
          KubernetesServiceGrpc.getCreateNodePoolMethod = getCreateNodePoolMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateNodePool"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new KubernetesServiceMethodDescriptorSupplier("CreateNodePool"))
              .build();
        }
      }
    }
    return getCreateNodePoolMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest,
      com.google.longrunning.Operation> getUpdateNodePoolMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateNodePool",
      requestType = cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest,
      com.google.longrunning.Operation> getUpdateNodePoolMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest, com.google.longrunning.Operation> getUpdateNodePoolMethod;
    if ((getUpdateNodePoolMethod = KubernetesServiceGrpc.getUpdateNodePoolMethod) == null) {
      synchronized (KubernetesServiceGrpc.class) {
        if ((getUpdateNodePoolMethod = KubernetesServiceGrpc.getUpdateNodePoolMethod) == null) {
          KubernetesServiceGrpc.getUpdateNodePoolMethod = getUpdateNodePoolMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateNodePool"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new KubernetesServiceMethodDescriptorSupplier("UpdateNodePool"))
              .build();
        }
      }
    }
    return getUpdateNodePoolMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest,
      com.google.longrunning.Operation> getDeleteNodePoolMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteNodePool",
      requestType = cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest,
      com.google.longrunning.Operation> getDeleteNodePoolMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest, com.google.longrunning.Operation> getDeleteNodePoolMethod;
    if ((getDeleteNodePoolMethod = KubernetesServiceGrpc.getDeleteNodePoolMethod) == null) {
      synchronized (KubernetesServiceGrpc.class) {
        if ((getDeleteNodePoolMethod = KubernetesServiceGrpc.getDeleteNodePoolMethod) == null) {
          KubernetesServiceGrpc.getDeleteNodePoolMethod = getDeleteNodePoolMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteNodePool"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new KubernetesServiceMethodDescriptorSupplier("DeleteNodePool"))
              .build();
        }
      }
    }
    return getDeleteNodePoolMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest,
      cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse> getListNodesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListNodes",
      requestType = cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest.class,
      responseType = cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest,
      cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse> getListNodesMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest, cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse> getListNodesMethod;
    if ((getListNodesMethod = KubernetesServiceGrpc.getListNodesMethod) == null) {
      synchronized (KubernetesServiceGrpc.class) {
        if ((getListNodesMethod = KubernetesServiceGrpc.getListNodesMethod) == null) {
          KubernetesServiceGrpc.getListNodesMethod = getListNodesMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest, cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListNodes"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new KubernetesServiceMethodDescriptorSupplier("ListNodes"))
              .build();
        }
      }
    }
    return getListNodesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest,
      cloud.cbws.api.kubernetes.v1alpha1.Node> getGetNodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetNode",
      requestType = cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest.class,
      responseType = cloud.cbws.api.kubernetes.v1alpha1.Node.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest,
      cloud.cbws.api.kubernetes.v1alpha1.Node> getGetNodeMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest, cloud.cbws.api.kubernetes.v1alpha1.Node> getGetNodeMethod;
    if ((getGetNodeMethod = KubernetesServiceGrpc.getGetNodeMethod) == null) {
      synchronized (KubernetesServiceGrpc.class) {
        if ((getGetNodeMethod = KubernetesServiceGrpc.getGetNodeMethod) == null) {
          KubernetesServiceGrpc.getGetNodeMethod = getGetNodeMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest, cloud.cbws.api.kubernetes.v1alpha1.Node>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetNode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.kubernetes.v1alpha1.Node.getDefaultInstance()))
              .setSchemaDescriptor(new KubernetesServiceMethodDescriptorSupplier("GetNode"))
              .build();
        }
      }
    }
    return getGetNodeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static KubernetesServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KubernetesServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KubernetesServiceStub>() {
        @java.lang.Override
        public KubernetesServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KubernetesServiceStub(channel, callOptions);
        }
      };
    return KubernetesServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static KubernetesServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KubernetesServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KubernetesServiceBlockingV2Stub>() {
        @java.lang.Override
        public KubernetesServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KubernetesServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return KubernetesServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static KubernetesServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KubernetesServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KubernetesServiceBlockingStub>() {
        @java.lang.Override
        public KubernetesServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KubernetesServiceBlockingStub(channel, callOptions);
        }
      };
    return KubernetesServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static KubernetesServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<KubernetesServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<KubernetesServiceFutureStub>() {
        @java.lang.Override
        public KubernetesServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new KubernetesServiceFutureStub(channel, callOptions);
        }
      };
    return KubernetesServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Manages Kubernetes clusters, their node pools and their nodes.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Lists the clusters in a region, or in every region of a project.
     * </pre>
     */
    default void listClusters(cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListClustersMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets a cluster.
     * </pre>
     */
    default void getCluster(cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.Cluster> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetClusterMethod(), responseObserver);
    }

    /**
     * <pre>
     * Changes the Kubernetes version or the settings of a cluster.
     * </pre>
     */
    default void updateCluster(cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateClusterMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lists the node pools of a cluster.
     * </pre>
     */
    default void listNodePools(cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListNodePoolsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets a node pool.
     * </pre>
     */
    default void getNodePool(cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.NodePool> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetNodePoolMethod(), responseObserver);
    }

    /**
     * <pre>
     * Adds a node pool to a cluster.
     * </pre>
     */
    default void createNodePool(cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateNodePoolMethod(), responseObserver);
    }

    /**
     * <pre>
     * Changes the size, machine type, version, autoscaling or service account of
     * a node pool.
     * </pre>
     */
    default void updateNodePool(cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateNodePoolMethod(), responseObserver);
    }

    /**
     * <pre>
     * Removes a node pool and its nodes from a cluster. The nodes are drained
     * first.
     * </pre>
     */
    default void deleteNodePool(cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteNodePoolMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lists the nodes of a node pool, or of every node pool in a cluster.
     * </pre>
     */
    default void listNodes(cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListNodesMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets a node.
     * </pre>
     */
    default void getNode(cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.Node> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetNodeMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service KubernetesService.
   * <pre>
   * Manages Kubernetes clusters, their node pools and their nodes.
   * </pre>
   */
  public static abstract class KubernetesServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return KubernetesServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service KubernetesService.
   * <pre>
   * Manages Kubernetes clusters, their node pools and their nodes.
   * </pre>
   */
  public static final class KubernetesServiceStub
      extends io.grpc.stub.AbstractAsyncStub<KubernetesServiceStub> {
    private KubernetesServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KubernetesServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KubernetesServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the clusters in a region, or in every region of a project.
     * </pre>
     */
    public void listClusters(cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListClustersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets a cluster.
     * </pre>
     */
    public void getCluster(cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.Cluster> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetClusterMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Changes the Kubernetes version or the settings of a cluster.
     * </pre>
     */
    public void updateCluster(cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateClusterMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lists the node pools of a cluster.
     * </pre>
     */
    public void listNodePools(cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListNodePoolsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets a node pool.
     * </pre>
     */
    public void getNodePool(cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.NodePool> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetNodePoolMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Adds a node pool to a cluster.
     * </pre>
     */
    public void createNodePool(cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateNodePoolMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Changes the size, machine type, version, autoscaling or service account of
     * a node pool.
     * </pre>
     */
    public void updateNodePool(cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateNodePoolMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Removes a node pool and its nodes from a cluster. The nodes are drained
     * first.
     * </pre>
     */
    public void deleteNodePool(cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteNodePoolMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lists the nodes of a node pool, or of every node pool in a cluster.
     * </pre>
     */
    public void listNodes(cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListNodesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets a node.
     * </pre>
     */
    public void getNode(cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.Node> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetNodeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service KubernetesService.
   * <pre>
   * Manages Kubernetes clusters, their node pools and their nodes.
   * </pre>
   */
  public static final class KubernetesServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<KubernetesServiceBlockingV2Stub> {
    private KubernetesServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KubernetesServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KubernetesServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the clusters in a region, or in every region of a project.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse listClusters(cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListClustersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a cluster.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.Cluster getCluster(cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetClusterMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Changes the Kubernetes version or the settings of a cluster.
     * </pre>
     */
    public com.google.longrunning.Operation updateCluster(cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateClusterMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the node pools of a cluster.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse listNodePools(cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListNodePoolsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a node pool.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.NodePool getNodePool(cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetNodePoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Adds a node pool to a cluster.
     * </pre>
     */
    public com.google.longrunning.Operation createNodePool(cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateNodePoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Changes the size, machine type, version, autoscaling or service account of
     * a node pool.
     * </pre>
     */
    public com.google.longrunning.Operation updateNodePool(cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateNodePoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Removes a node pool and its nodes from a cluster. The nodes are drained
     * first.
     * </pre>
     */
    public com.google.longrunning.Operation deleteNodePool(cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteNodePoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the nodes of a node pool, or of every node pool in a cluster.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse listNodes(cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListNodesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a node.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.Node getNode(cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetNodeMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service KubernetesService.
   * <pre>
   * Manages Kubernetes clusters, their node pools and their nodes.
   * </pre>
   */
  public static final class KubernetesServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<KubernetesServiceBlockingStub> {
    private KubernetesServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KubernetesServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KubernetesServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the clusters in a region, or in every region of a project.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse listClusters(cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListClustersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a cluster.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.Cluster getCluster(cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetClusterMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Changes the Kubernetes version or the settings of a cluster.
     * </pre>
     */
    public com.google.longrunning.Operation updateCluster(cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateClusterMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the node pools of a cluster.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse listNodePools(cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListNodePoolsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a node pool.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.NodePool getNodePool(cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetNodePoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Adds a node pool to a cluster.
     * </pre>
     */
    public com.google.longrunning.Operation createNodePool(cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateNodePoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Changes the size, machine type, version, autoscaling or service account of
     * a node pool.
     * </pre>
     */
    public com.google.longrunning.Operation updateNodePool(cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateNodePoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Removes a node pool and its nodes from a cluster. The nodes are drained
     * first.
     * </pre>
     */
    public com.google.longrunning.Operation deleteNodePool(cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteNodePoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the nodes of a node pool, or of every node pool in a cluster.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse listNodes(cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListNodesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a node.
     * </pre>
     */
    public cloud.cbws.api.kubernetes.v1alpha1.Node getNode(cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetNodeMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service KubernetesService.
   * <pre>
   * Manages Kubernetes clusters, their node pools and their nodes.
   * </pre>
   */
  public static final class KubernetesServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<KubernetesServiceFutureStub> {
    private KubernetesServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected KubernetesServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new KubernetesServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the clusters in a region, or in every region of a project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse> listClusters(
        cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListClustersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets a cluster.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.kubernetes.v1alpha1.Cluster> getCluster(
        cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetClusterMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Changes the Kubernetes version or the settings of a cluster.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> updateCluster(
        cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateClusterMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lists the node pools of a cluster.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse> listNodePools(
        cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListNodePoolsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets a node pool.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.kubernetes.v1alpha1.NodePool> getNodePool(
        cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetNodePoolMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Adds a node pool to a cluster.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> createNodePool(
        cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateNodePoolMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Changes the size, machine type, version, autoscaling or service account of
     * a node pool.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> updateNodePool(
        cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateNodePoolMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Removes a node pool and its nodes from a cluster. The nodes are drained
     * first.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> deleteNodePool(
        cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteNodePoolMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lists the nodes of a node pool, or of every node pool in a cluster.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse> listNodes(
        cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListNodesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets a node.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.kubernetes.v1alpha1.Node> getNode(
        cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetNodeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_CLUSTERS = 0;
  private static final int METHODID_GET_CLUSTER = 1;
  private static final int METHODID_UPDATE_CLUSTER = 2;
  private static final int METHODID_LIST_NODE_POOLS = 3;
  private static final int METHODID_GET_NODE_POOL = 4;
  private static final int METHODID_CREATE_NODE_POOL = 5;
  private static final int METHODID_UPDATE_NODE_POOL = 6;
  private static final int METHODID_DELETE_NODE_POOL = 7;
  private static final int METHODID_LIST_NODES = 8;
  private static final int METHODID_GET_NODE = 9;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_CLUSTERS:
          serviceImpl.listClusters((cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse>) responseObserver);
          break;
        case METHODID_GET_CLUSTER:
          serviceImpl.getCluster((cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.Cluster>) responseObserver);
          break;
        case METHODID_UPDATE_CLUSTER:
          serviceImpl.updateCluster((cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_LIST_NODE_POOLS:
          serviceImpl.listNodePools((cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse>) responseObserver);
          break;
        case METHODID_GET_NODE_POOL:
          serviceImpl.getNodePool((cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.NodePool>) responseObserver);
          break;
        case METHODID_CREATE_NODE_POOL:
          serviceImpl.createNodePool((cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_UPDATE_NODE_POOL:
          serviceImpl.updateNodePool((cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_DELETE_NODE_POOL:
          serviceImpl.deleteNodePool((cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_LIST_NODES:
          serviceImpl.listNodes((cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse>) responseObserver);
          break;
        case METHODID_GET_NODE:
          serviceImpl.getNode((cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.kubernetes.v1alpha1.Node>) responseObserver);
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

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getListClustersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.kubernetes.v1alpha1.ListClustersRequest,
              cloud.cbws.api.kubernetes.v1alpha1.ListClustersResponse>(
                service, METHODID_LIST_CLUSTERS)))
        .addMethod(
          getGetClusterMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.kubernetes.v1alpha1.GetClusterRequest,
              cloud.cbws.api.kubernetes.v1alpha1.Cluster>(
                service, METHODID_GET_CLUSTER)))
        .addMethod(
          getUpdateClusterMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.kubernetes.v1alpha1.UpdateClusterRequest,
              com.google.longrunning.Operation>(
                service, METHODID_UPDATE_CLUSTER)))
        .addMethod(
          getListNodePoolsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsRequest,
              cloud.cbws.api.kubernetes.v1alpha1.ListNodePoolsResponse>(
                service, METHODID_LIST_NODE_POOLS)))
        .addMethod(
          getGetNodePoolMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.kubernetes.v1alpha1.GetNodePoolRequest,
              cloud.cbws.api.kubernetes.v1alpha1.NodePool>(
                service, METHODID_GET_NODE_POOL)))
        .addMethod(
          getCreateNodePoolMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.kubernetes.v1alpha1.CreateNodePoolRequest,
              com.google.longrunning.Operation>(
                service, METHODID_CREATE_NODE_POOL)))
        .addMethod(
          getUpdateNodePoolMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.kubernetes.v1alpha1.UpdateNodePoolRequest,
              com.google.longrunning.Operation>(
                service, METHODID_UPDATE_NODE_POOL)))
        .addMethod(
          getDeleteNodePoolMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.kubernetes.v1alpha1.DeleteNodePoolRequest,
              com.google.longrunning.Operation>(
                service, METHODID_DELETE_NODE_POOL)))
        .addMethod(
          getListNodesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.kubernetes.v1alpha1.ListNodesRequest,
              cloud.cbws.api.kubernetes.v1alpha1.ListNodesResponse>(
                service, METHODID_LIST_NODES)))
        .addMethod(
          getGetNodeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.kubernetes.v1alpha1.GetNodeRequest,
              cloud.cbws.api.kubernetes.v1alpha1.Node>(
                service, METHODID_GET_NODE)))
        .build();
  }

  private static abstract class KubernetesServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    KubernetesServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cloud.cbws.api.kubernetes.v1alpha1.KubernetesProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("KubernetesService");
    }
  }

  private static final class KubernetesServiceFileDescriptorSupplier
      extends KubernetesServiceBaseDescriptorSupplier {
    KubernetesServiceFileDescriptorSupplier() {}
  }

  private static final class KubernetesServiceMethodDescriptorSupplier
      extends KubernetesServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    KubernetesServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (KubernetesServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new KubernetesServiceFileDescriptorSupplier())
              .addMethod(getListClustersMethod())
              .addMethod(getGetClusterMethod())
              .addMethod(getUpdateClusterMethod())
              .addMethod(getListNodePoolsMethod())
              .addMethod(getGetNodePoolMethod())
              .addMethod(getCreateNodePoolMethod())
              .addMethod(getUpdateNodePoolMethod())
              .addMethod(getDeleteNodePoolMethod())
              .addMethod(getListNodesMethod())
              .addMethod(getGetNodeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
