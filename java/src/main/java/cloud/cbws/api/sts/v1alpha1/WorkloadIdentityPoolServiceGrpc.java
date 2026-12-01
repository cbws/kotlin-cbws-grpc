package cloud.cbws.api.sts.v1alpha1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Manages workload identity pools and the providers they trust.
 * A workload identity pool lets workloads outside CBWS, such as CI jobs or
 * pods in a Kubernetes cluster, act as a service account without a key file.
 * A provider names one external token issuer and says which of its tokens the
 * pool accepts. A workload exchanges a token from that issuer at the security
 * token service for a short-lived CBWS token, and then asks IAM for a token of
 * a service account it may impersonate.
 * `{project}` in a request accepts the project's id or its name. Responses
 * name the project by its name, such as `projects/my-project`, as the other
 * CBWS APIs do.
 * Every method checks its permission on the project, and needs
 * `sts.cbws.cloud` enabled on the project.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class WorkloadIdentityPoolServiceGrpc {

  private WorkloadIdentityPoolServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "cbws.sts.v1alpha1.WorkloadIdentityPoolService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest,
      cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse> getListWorkloadIdentityPoolsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListWorkloadIdentityPools",
      requestType = cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest,
      cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse> getListWorkloadIdentityPoolsMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest, cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse> getListWorkloadIdentityPoolsMethod;
    if ((getListWorkloadIdentityPoolsMethod = WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityPoolsMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getListWorkloadIdentityPoolsMethod = WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityPoolsMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityPoolsMethod = getListWorkloadIdentityPoolsMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest, cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListWorkloadIdentityPools"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("ListWorkloadIdentityPools"))
              .build();
        }
      }
    }
    return getListWorkloadIdentityPoolsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getGetWorkloadIdentityPoolMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetWorkloadIdentityPool",
      requestType = cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getGetWorkloadIdentityPoolMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getGetWorkloadIdentityPoolMethod;
    if ((getGetWorkloadIdentityPoolMethod = WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityPoolMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getGetWorkloadIdentityPoolMethod = WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityPoolMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityPoolMethod = getGetWorkloadIdentityPoolMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetWorkloadIdentityPool"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("GetWorkloadIdentityPool"))
              .build();
        }
      }
    }
    return getGetWorkloadIdentityPoolMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getCreateWorkloadIdentityPoolMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateWorkloadIdentityPool",
      requestType = cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getCreateWorkloadIdentityPoolMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getCreateWorkloadIdentityPoolMethod;
    if ((getCreateWorkloadIdentityPoolMethod = WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityPoolMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getCreateWorkloadIdentityPoolMethod = WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityPoolMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityPoolMethod = getCreateWorkloadIdentityPoolMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateWorkloadIdentityPool"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("CreateWorkloadIdentityPool"))
              .build();
        }
      }
    }
    return getCreateWorkloadIdentityPoolMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getUpdateWorkloadIdentityPoolMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateWorkloadIdentityPool",
      requestType = cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getUpdateWorkloadIdentityPoolMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getUpdateWorkloadIdentityPoolMethod;
    if ((getUpdateWorkloadIdentityPoolMethod = WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityPoolMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getUpdateWorkloadIdentityPoolMethod = WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityPoolMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityPoolMethod = getUpdateWorkloadIdentityPoolMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateWorkloadIdentityPool"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("UpdateWorkloadIdentityPool"))
              .build();
        }
      }
    }
    return getUpdateWorkloadIdentityPoolMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getDeleteWorkloadIdentityPoolMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteWorkloadIdentityPool",
      requestType = cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getDeleteWorkloadIdentityPoolMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getDeleteWorkloadIdentityPoolMethod;
    if ((getDeleteWorkloadIdentityPoolMethod = WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityPoolMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getDeleteWorkloadIdentityPoolMethod = WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityPoolMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityPoolMethod = getDeleteWorkloadIdentityPoolMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteWorkloadIdentityPool"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("DeleteWorkloadIdentityPool"))
              .build();
        }
      }
    }
    return getDeleteWorkloadIdentityPoolMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getUndeleteWorkloadIdentityPoolMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UndeleteWorkloadIdentityPool",
      requestType = cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getUndeleteWorkloadIdentityPoolMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getUndeleteWorkloadIdentityPoolMethod;
    if ((getUndeleteWorkloadIdentityPoolMethod = WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityPoolMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getUndeleteWorkloadIdentityPoolMethod = WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityPoolMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityPoolMethod = getUndeleteWorkloadIdentityPoolMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UndeleteWorkloadIdentityPool"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("UndeleteWorkloadIdentityPool"))
              .build();
        }
      }
    }
    return getUndeleteWorkloadIdentityPoolMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest,
      cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse> getListWorkloadIdentityProvidersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListWorkloadIdentityProviders",
      requestType = cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest,
      cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse> getListWorkloadIdentityProvidersMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest, cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse> getListWorkloadIdentityProvidersMethod;
    if ((getListWorkloadIdentityProvidersMethod = WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityProvidersMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getListWorkloadIdentityProvidersMethod = WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityProvidersMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getListWorkloadIdentityProvidersMethod = getListWorkloadIdentityProvidersMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest, cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListWorkloadIdentityProviders"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("ListWorkloadIdentityProviders"))
              .build();
        }
      }
    }
    return getListWorkloadIdentityProvidersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getGetWorkloadIdentityProviderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetWorkloadIdentityProvider",
      requestType = cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getGetWorkloadIdentityProviderMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getGetWorkloadIdentityProviderMethod;
    if ((getGetWorkloadIdentityProviderMethod = WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityProviderMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getGetWorkloadIdentityProviderMethod = WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityProviderMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getGetWorkloadIdentityProviderMethod = getGetWorkloadIdentityProviderMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetWorkloadIdentityProvider"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("GetWorkloadIdentityProvider"))
              .build();
        }
      }
    }
    return getGetWorkloadIdentityProviderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getCreateWorkloadIdentityProviderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateWorkloadIdentityProvider",
      requestType = cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getCreateWorkloadIdentityProviderMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getCreateWorkloadIdentityProviderMethod;
    if ((getCreateWorkloadIdentityProviderMethod = WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityProviderMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getCreateWorkloadIdentityProviderMethod = WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityProviderMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getCreateWorkloadIdentityProviderMethod = getCreateWorkloadIdentityProviderMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateWorkloadIdentityProvider"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("CreateWorkloadIdentityProvider"))
              .build();
        }
      }
    }
    return getCreateWorkloadIdentityProviderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getUpdateWorkloadIdentityProviderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateWorkloadIdentityProvider",
      requestType = cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getUpdateWorkloadIdentityProviderMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getUpdateWorkloadIdentityProviderMethod;
    if ((getUpdateWorkloadIdentityProviderMethod = WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityProviderMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getUpdateWorkloadIdentityProviderMethod = WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityProviderMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getUpdateWorkloadIdentityProviderMethod = getUpdateWorkloadIdentityProviderMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateWorkloadIdentityProvider"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("UpdateWorkloadIdentityProvider"))
              .build();
        }
      }
    }
    return getUpdateWorkloadIdentityProviderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getDeleteWorkloadIdentityProviderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteWorkloadIdentityProvider",
      requestType = cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getDeleteWorkloadIdentityProviderMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getDeleteWorkloadIdentityProviderMethod;
    if ((getDeleteWorkloadIdentityProviderMethod = WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityProviderMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getDeleteWorkloadIdentityProviderMethod = WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityProviderMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getDeleteWorkloadIdentityProviderMethod = getDeleteWorkloadIdentityProviderMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteWorkloadIdentityProvider"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("DeleteWorkloadIdentityProvider"))
              .build();
        }
      }
    }
    return getDeleteWorkloadIdentityProviderMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getUndeleteWorkloadIdentityProviderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UndeleteWorkloadIdentityProvider",
      requestType = cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest.class,
      responseType = cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest,
      cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getUndeleteWorkloadIdentityProviderMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getUndeleteWorkloadIdentityProviderMethod;
    if ((getUndeleteWorkloadIdentityProviderMethod = WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityProviderMethod) == null) {
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        if ((getUndeleteWorkloadIdentityProviderMethod = WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityProviderMethod) == null) {
          WorkloadIdentityPoolServiceGrpc.getUndeleteWorkloadIdentityProviderMethod = getUndeleteWorkloadIdentityProviderMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest, cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UndeleteWorkloadIdentityProvider"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider.getDefaultInstance()))
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceMethodDescriptorSupplier("UndeleteWorkloadIdentityProvider"))
              .build();
        }
      }
    }
    return getUndeleteWorkloadIdentityProviderMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static WorkloadIdentityPoolServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkloadIdentityPoolServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkloadIdentityPoolServiceStub>() {
        @java.lang.Override
        public WorkloadIdentityPoolServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkloadIdentityPoolServiceStub(channel, callOptions);
        }
      };
    return WorkloadIdentityPoolServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static WorkloadIdentityPoolServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkloadIdentityPoolServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkloadIdentityPoolServiceBlockingV2Stub>() {
        @java.lang.Override
        public WorkloadIdentityPoolServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkloadIdentityPoolServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return WorkloadIdentityPoolServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static WorkloadIdentityPoolServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkloadIdentityPoolServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkloadIdentityPoolServiceBlockingStub>() {
        @java.lang.Override
        public WorkloadIdentityPoolServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkloadIdentityPoolServiceBlockingStub(channel, callOptions);
        }
      };
    return WorkloadIdentityPoolServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static WorkloadIdentityPoolServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkloadIdentityPoolServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkloadIdentityPoolServiceFutureStub>() {
        @java.lang.Override
        public WorkloadIdentityPoolServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkloadIdentityPoolServiceFutureStub(channel, callOptions);
        }
      };
    return WorkloadIdentityPoolServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Manages workload identity pools and the providers they trust.
   * A workload identity pool lets workloads outside CBWS, such as CI jobs or
   * pods in a Kubernetes cluster, act as a service account without a key file.
   * A provider names one external token issuer and says which of its tokens the
   * pool accepts. A workload exchanges a token from that issuer at the security
   * token service for a short-lived CBWS token, and then asks IAM for a token of
   * a service account it may impersonate.
   * `{project}` in a request accepts the project's id or its name. Responses
   * name the project by its name, such as `projects/my-project`, as the other
   * CBWS APIs do.
   * Every method checks its permission on the project, and needs
   * `sts.cbws.cloud` enabled on the project.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Lists the workload identity pools of a project, by name. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/list` on the project.
     * </pre>
     */
    default void listWorkloadIdentityPools(cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListWorkloadIdentityPoolsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/get` on the project.
     * </pre>
     */
    default void getWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetWorkloadIdentityPoolMethod(), responseObserver);
    }

    /**
     * <pre>
     * Creates a workload identity pool in a project. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/create` on the project.
     * A pool trusts nothing until a provider is created in it.
     * </pre>
     */
    default void createWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateWorkloadIdentityPoolMethod(), responseObserver);
    }

    /**
     * <pre>
     * Updates a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/update` on the project.
     * </pre>
     */
    default void updateWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateWorkloadIdentityPoolMethod(), responseObserver);
    }

    /**
     * <pre>
     * Deletes a workload identity pool and returns it in state
     * `STATE_DELETED`. Requires `sts.cbws.cloud/WorkloadIdentityPool/delete`
     * on the project.
     * No token is exchanged through the pool from then on, whatever the state
     * of its providers. The pool and its providers are kept, so
     * [UndeleteWorkloadIdentityPool][cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityPool]
     * restores it as it was. Its name stays taken while it is kept.
     * </pre>
     */
    default void deleteWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteWorkloadIdentityPoolMethod(), responseObserver);
    }

    /**
     * <pre>
     * Restores a deleted workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/undelete` on the project.
     * </pre>
     */
    default void undeleteWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUndeleteWorkloadIdentityPoolMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lists the providers of a workload identity pool, by name. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/list` on the project.
     * </pre>
     */
    default void listWorkloadIdentityProviders(cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListWorkloadIdentityProvidersMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets a workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/get` on the project.
     * </pre>
     */
    default void getWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetWorkloadIdentityProviderMethod(), responseObserver);
    }

    /**
     * <pre>
     * Creates a provider in a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/create` on the project.
     * </pre>
     */
    default void createWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateWorkloadIdentityProviderMethod(), responseObserver);
    }

    /**
     * <pre>
     * Updates a workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/update` on the project.
     * A change applies to the next exchange. Tokens that were already
     * exchanged stay valid until they expire.
     * </pre>
     */
    default void updateWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateWorkloadIdentityProviderMethod(), responseObserver);
    }

    /**
     * <pre>
     * Deletes a workload identity provider and returns it in state
     * `STATE_DELETED`. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/delete` on the project.
     * No token is exchanged through the provider from then on. The provider is
     * kept, so
     * [UndeleteWorkloadIdentityProvider][cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityProvider]
     * restores it as it was. Its name stays taken while it is kept.
     * </pre>
     */
    default void deleteWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteWorkloadIdentityProviderMethod(), responseObserver);
    }

    /**
     * <pre>
     * Restores a deleted workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/undelete` on the project.
     * </pre>
     */
    default void undeleteWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUndeleteWorkloadIdentityProviderMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service WorkloadIdentityPoolService.
   * <pre>
   * Manages workload identity pools and the providers they trust.
   * A workload identity pool lets workloads outside CBWS, such as CI jobs or
   * pods in a Kubernetes cluster, act as a service account without a key file.
   * A provider names one external token issuer and says which of its tokens the
   * pool accepts. A workload exchanges a token from that issuer at the security
   * token service for a short-lived CBWS token, and then asks IAM for a token of
   * a service account it may impersonate.
   * `{project}` in a request accepts the project's id or its name. Responses
   * name the project by its name, such as `projects/my-project`, as the other
   * CBWS APIs do.
   * Every method checks its permission on the project, and needs
   * `sts.cbws.cloud` enabled on the project.
   * </pre>
   */
  public static abstract class WorkloadIdentityPoolServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return WorkloadIdentityPoolServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service WorkloadIdentityPoolService.
   * <pre>
   * Manages workload identity pools and the providers they trust.
   * A workload identity pool lets workloads outside CBWS, such as CI jobs or
   * pods in a Kubernetes cluster, act as a service account without a key file.
   * A provider names one external token issuer and says which of its tokens the
   * pool accepts. A workload exchanges a token from that issuer at the security
   * token service for a short-lived CBWS token, and then asks IAM for a token of
   * a service account it may impersonate.
   * `{project}` in a request accepts the project's id or its name. Responses
   * name the project by its name, such as `projects/my-project`, as the other
   * CBWS APIs do.
   * Every method checks its permission on the project, and needs
   * `sts.cbws.cloud` enabled on the project.
   * </pre>
   */
  public static final class WorkloadIdentityPoolServiceStub
      extends io.grpc.stub.AbstractAsyncStub<WorkloadIdentityPoolServiceStub> {
    private WorkloadIdentityPoolServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkloadIdentityPoolServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkloadIdentityPoolServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the workload identity pools of a project, by name. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/list` on the project.
     * </pre>
     */
    public void listWorkloadIdentityPools(cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListWorkloadIdentityPoolsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/get` on the project.
     * </pre>
     */
    public void getWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetWorkloadIdentityPoolMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Creates a workload identity pool in a project. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/create` on the project.
     * A pool trusts nothing until a provider is created in it.
     * </pre>
     */
    public void createWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateWorkloadIdentityPoolMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Updates a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/update` on the project.
     * </pre>
     */
    public void updateWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateWorkloadIdentityPoolMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Deletes a workload identity pool and returns it in state
     * `STATE_DELETED`. Requires `sts.cbws.cloud/WorkloadIdentityPool/delete`
     * on the project.
     * No token is exchanged through the pool from then on, whatever the state
     * of its providers. The pool and its providers are kept, so
     * [UndeleteWorkloadIdentityPool][cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityPool]
     * restores it as it was. Its name stays taken while it is kept.
     * </pre>
     */
    public void deleteWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteWorkloadIdentityPoolMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Restores a deleted workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/undelete` on the project.
     * </pre>
     */
    public void undeleteWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUndeleteWorkloadIdentityPoolMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lists the providers of a workload identity pool, by name. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/list` on the project.
     * </pre>
     */
    public void listWorkloadIdentityProviders(cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListWorkloadIdentityProvidersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets a workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/get` on the project.
     * </pre>
     */
    public void getWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetWorkloadIdentityProviderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Creates a provider in a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/create` on the project.
     * </pre>
     */
    public void createWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateWorkloadIdentityProviderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Updates a workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/update` on the project.
     * A change applies to the next exchange. Tokens that were already
     * exchanged stay valid until they expire.
     * </pre>
     */
    public void updateWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateWorkloadIdentityProviderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Deletes a workload identity provider and returns it in state
     * `STATE_DELETED`. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/delete` on the project.
     * No token is exchanged through the provider from then on. The provider is
     * kept, so
     * [UndeleteWorkloadIdentityProvider][cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityProvider]
     * restores it as it was. Its name stays taken while it is kept.
     * </pre>
     */
    public void deleteWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteWorkloadIdentityProviderMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Restores a deleted workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/undelete` on the project.
     * </pre>
     */
    public void undeleteWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUndeleteWorkloadIdentityProviderMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service WorkloadIdentityPoolService.
   * <pre>
   * Manages workload identity pools and the providers they trust.
   * A workload identity pool lets workloads outside CBWS, such as CI jobs or
   * pods in a Kubernetes cluster, act as a service account without a key file.
   * A provider names one external token issuer and says which of its tokens the
   * pool accepts. A workload exchanges a token from that issuer at the security
   * token service for a short-lived CBWS token, and then asks IAM for a token of
   * a service account it may impersonate.
   * `{project}` in a request accepts the project's id or its name. Responses
   * name the project by its name, such as `projects/my-project`, as the other
   * CBWS APIs do.
   * Every method checks its permission on the project, and needs
   * `sts.cbws.cloud` enabled on the project.
   * </pre>
   */
  public static final class WorkloadIdentityPoolServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<WorkloadIdentityPoolServiceBlockingV2Stub> {
    private WorkloadIdentityPoolServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkloadIdentityPoolServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkloadIdentityPoolServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the workload identity pools of a project, by name. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/list` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse listWorkloadIdentityPools(cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListWorkloadIdentityPoolsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/get` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool getWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetWorkloadIdentityPoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Creates a workload identity pool in a project. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/create` on the project.
     * A pool trusts nothing until a provider is created in it.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool createWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateWorkloadIdentityPoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Updates a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/update` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool updateWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateWorkloadIdentityPoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Deletes a workload identity pool and returns it in state
     * `STATE_DELETED`. Requires `sts.cbws.cloud/WorkloadIdentityPool/delete`
     * on the project.
     * No token is exchanged through the pool from then on, whatever the state
     * of its providers. The pool and its providers are kept, so
     * [UndeleteWorkloadIdentityPool][cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityPool]
     * restores it as it was. Its name stays taken while it is kept.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool deleteWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteWorkloadIdentityPoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Restores a deleted workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/undelete` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool undeleteWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUndeleteWorkloadIdentityPoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the providers of a workload identity pool, by name. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/list` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse listWorkloadIdentityProviders(cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListWorkloadIdentityProvidersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/get` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider getWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetWorkloadIdentityProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Creates a provider in a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/create` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider createWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateWorkloadIdentityProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Updates a workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/update` on the project.
     * A change applies to the next exchange. Tokens that were already
     * exchanged stay valid until they expire.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider updateWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateWorkloadIdentityProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Deletes a workload identity provider and returns it in state
     * `STATE_DELETED`. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/delete` on the project.
     * No token is exchanged through the provider from then on. The provider is
     * kept, so
     * [UndeleteWorkloadIdentityProvider][cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityProvider]
     * restores it as it was. Its name stays taken while it is kept.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider deleteWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteWorkloadIdentityProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Restores a deleted workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/undelete` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider undeleteWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUndeleteWorkloadIdentityProviderMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service WorkloadIdentityPoolService.
   * <pre>
   * Manages workload identity pools and the providers they trust.
   * A workload identity pool lets workloads outside CBWS, such as CI jobs or
   * pods in a Kubernetes cluster, act as a service account without a key file.
   * A provider names one external token issuer and says which of its tokens the
   * pool accepts. A workload exchanges a token from that issuer at the security
   * token service for a short-lived CBWS token, and then asks IAM for a token of
   * a service account it may impersonate.
   * `{project}` in a request accepts the project's id or its name. Responses
   * name the project by its name, such as `projects/my-project`, as the other
   * CBWS APIs do.
   * Every method checks its permission on the project, and needs
   * `sts.cbws.cloud` enabled on the project.
   * </pre>
   */
  public static final class WorkloadIdentityPoolServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<WorkloadIdentityPoolServiceBlockingStub> {
    private WorkloadIdentityPoolServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkloadIdentityPoolServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkloadIdentityPoolServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the workload identity pools of a project, by name. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/list` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse listWorkloadIdentityPools(cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListWorkloadIdentityPoolsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/get` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool getWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetWorkloadIdentityPoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Creates a workload identity pool in a project. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/create` on the project.
     * A pool trusts nothing until a provider is created in it.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool createWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateWorkloadIdentityPoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Updates a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/update` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool updateWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateWorkloadIdentityPoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Deletes a workload identity pool and returns it in state
     * `STATE_DELETED`. Requires `sts.cbws.cloud/WorkloadIdentityPool/delete`
     * on the project.
     * No token is exchanged through the pool from then on, whatever the state
     * of its providers. The pool and its providers are kept, so
     * [UndeleteWorkloadIdentityPool][cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityPool]
     * restores it as it was. Its name stays taken while it is kept.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool deleteWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteWorkloadIdentityPoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Restores a deleted workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/undelete` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool undeleteWorkloadIdentityPool(cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUndeleteWorkloadIdentityPoolMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the providers of a workload identity pool, by name. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/list` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse listWorkloadIdentityProviders(cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListWorkloadIdentityProvidersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/get` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider getWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetWorkloadIdentityProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Creates a provider in a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/create` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider createWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateWorkloadIdentityProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Updates a workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/update` on the project.
     * A change applies to the next exchange. Tokens that were already
     * exchanged stay valid until they expire.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider updateWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateWorkloadIdentityProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Deletes a workload identity provider and returns it in state
     * `STATE_DELETED`. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/delete` on the project.
     * No token is exchanged through the provider from then on. The provider is
     * kept, so
     * [UndeleteWorkloadIdentityProvider][cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityProvider]
     * restores it as it was. Its name stays taken while it is kept.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider deleteWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteWorkloadIdentityProviderMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Restores a deleted workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/undelete` on the project.
     * </pre>
     */
    public cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider undeleteWorkloadIdentityProvider(cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUndeleteWorkloadIdentityProviderMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service WorkloadIdentityPoolService.
   * <pre>
   * Manages workload identity pools and the providers they trust.
   * A workload identity pool lets workloads outside CBWS, such as CI jobs or
   * pods in a Kubernetes cluster, act as a service account without a key file.
   * A provider names one external token issuer and says which of its tokens the
   * pool accepts. A workload exchanges a token from that issuer at the security
   * token service for a short-lived CBWS token, and then asks IAM for a token of
   * a service account it may impersonate.
   * `{project}` in a request accepts the project's id or its name. Responses
   * name the project by its name, such as `projects/my-project`, as the other
   * CBWS APIs do.
   * Every method checks its permission on the project, and needs
   * `sts.cbws.cloud` enabled on the project.
   * </pre>
   */
  public static final class WorkloadIdentityPoolServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<WorkloadIdentityPoolServiceFutureStub> {
    private WorkloadIdentityPoolServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkloadIdentityPoolServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkloadIdentityPoolServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the workload identity pools of a project, by name. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/list` on the project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse> listWorkloadIdentityPools(
        cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListWorkloadIdentityPoolsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/get` on the project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> getWorkloadIdentityPool(
        cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetWorkloadIdentityPoolMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Creates a workload identity pool in a project. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/create` on the project.
     * A pool trusts nothing until a provider is created in it.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> createWorkloadIdentityPool(
        cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateWorkloadIdentityPoolMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Updates a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/update` on the project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> updateWorkloadIdentityPool(
        cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateWorkloadIdentityPoolMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Deletes a workload identity pool and returns it in state
     * `STATE_DELETED`. Requires `sts.cbws.cloud/WorkloadIdentityPool/delete`
     * on the project.
     * No token is exchanged through the pool from then on, whatever the state
     * of its providers. The pool and its providers are kept, so
     * [UndeleteWorkloadIdentityPool][cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityPool]
     * restores it as it was. Its name stays taken while it is kept.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> deleteWorkloadIdentityPool(
        cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteWorkloadIdentityPoolMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Restores a deleted workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityPool/undelete` on the project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool> undeleteWorkloadIdentityPool(
        cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUndeleteWorkloadIdentityPoolMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lists the providers of a workload identity pool, by name. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/list` on the project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse> listWorkloadIdentityProviders(
        cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListWorkloadIdentityProvidersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets a workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/get` on the project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> getWorkloadIdentityProvider(
        cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetWorkloadIdentityProviderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Creates a provider in a workload identity pool. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/create` on the project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> createWorkloadIdentityProvider(
        cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateWorkloadIdentityProviderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Updates a workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/update` on the project.
     * A change applies to the next exchange. Tokens that were already
     * exchanged stay valid until they expire.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> updateWorkloadIdentityProvider(
        cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateWorkloadIdentityProviderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Deletes a workload identity provider and returns it in state
     * `STATE_DELETED`. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/delete` on the project.
     * No token is exchanged through the provider from then on. The provider is
     * kept, so
     * [UndeleteWorkloadIdentityProvider][cbws.sts.v1alpha1.WorkloadIdentityPoolService.UndeleteWorkloadIdentityProvider]
     * restores it as it was. Its name stays taken while it is kept.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> deleteWorkloadIdentityProvider(
        cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteWorkloadIdentityProviderMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Restores a deleted workload identity provider. Requires
     * `sts.cbws.cloud/WorkloadIdentityProvider/undelete` on the project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider> undeleteWorkloadIdentityProvider(
        cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUndeleteWorkloadIdentityProviderMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_WORKLOAD_IDENTITY_POOLS = 0;
  private static final int METHODID_GET_WORKLOAD_IDENTITY_POOL = 1;
  private static final int METHODID_CREATE_WORKLOAD_IDENTITY_POOL = 2;
  private static final int METHODID_UPDATE_WORKLOAD_IDENTITY_POOL = 3;
  private static final int METHODID_DELETE_WORKLOAD_IDENTITY_POOL = 4;
  private static final int METHODID_UNDELETE_WORKLOAD_IDENTITY_POOL = 5;
  private static final int METHODID_LIST_WORKLOAD_IDENTITY_PROVIDERS = 6;
  private static final int METHODID_GET_WORKLOAD_IDENTITY_PROVIDER = 7;
  private static final int METHODID_CREATE_WORKLOAD_IDENTITY_PROVIDER = 8;
  private static final int METHODID_UPDATE_WORKLOAD_IDENTITY_PROVIDER = 9;
  private static final int METHODID_DELETE_WORKLOAD_IDENTITY_PROVIDER = 10;
  private static final int METHODID_UNDELETE_WORKLOAD_IDENTITY_PROVIDER = 11;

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
        case METHODID_LIST_WORKLOAD_IDENTITY_POOLS:
          serviceImpl.listWorkloadIdentityPools((cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse>) responseObserver);
          break;
        case METHODID_GET_WORKLOAD_IDENTITY_POOL:
          serviceImpl.getWorkloadIdentityPool((cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>) responseObserver);
          break;
        case METHODID_CREATE_WORKLOAD_IDENTITY_POOL:
          serviceImpl.createWorkloadIdentityPool((cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>) responseObserver);
          break;
        case METHODID_UPDATE_WORKLOAD_IDENTITY_POOL:
          serviceImpl.updateWorkloadIdentityPool((cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>) responseObserver);
          break;
        case METHODID_DELETE_WORKLOAD_IDENTITY_POOL:
          serviceImpl.deleteWorkloadIdentityPool((cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>) responseObserver);
          break;
        case METHODID_UNDELETE_WORKLOAD_IDENTITY_POOL:
          serviceImpl.undeleteWorkloadIdentityPool((cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>) responseObserver);
          break;
        case METHODID_LIST_WORKLOAD_IDENTITY_PROVIDERS:
          serviceImpl.listWorkloadIdentityProviders((cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse>) responseObserver);
          break;
        case METHODID_GET_WORKLOAD_IDENTITY_PROVIDER:
          serviceImpl.getWorkloadIdentityProvider((cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>) responseObserver);
          break;
        case METHODID_CREATE_WORKLOAD_IDENTITY_PROVIDER:
          serviceImpl.createWorkloadIdentityProvider((cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>) responseObserver);
          break;
        case METHODID_UPDATE_WORKLOAD_IDENTITY_PROVIDER:
          serviceImpl.updateWorkloadIdentityProvider((cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>) responseObserver);
          break;
        case METHODID_DELETE_WORKLOAD_IDENTITY_PROVIDER:
          serviceImpl.deleteWorkloadIdentityProvider((cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>) responseObserver);
          break;
        case METHODID_UNDELETE_WORKLOAD_IDENTITY_PROVIDER:
          serviceImpl.undeleteWorkloadIdentityProvider((cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>) responseObserver);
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
          getListWorkloadIdentityPoolsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsRequest,
              cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityPoolsResponse>(
                service, METHODID_LIST_WORKLOAD_IDENTITY_POOLS)))
        .addMethod(
          getGetWorkloadIdentityPoolMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityPoolRequest,
              cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>(
                service, METHODID_GET_WORKLOAD_IDENTITY_POOL)))
        .addMethod(
          getCreateWorkloadIdentityPoolMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityPoolRequest,
              cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>(
                service, METHODID_CREATE_WORKLOAD_IDENTITY_POOL)))
        .addMethod(
          getUpdateWorkloadIdentityPoolMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityPoolRequest,
              cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>(
                service, METHODID_UPDATE_WORKLOAD_IDENTITY_POOL)))
        .addMethod(
          getDeleteWorkloadIdentityPoolMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityPoolRequest,
              cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>(
                service, METHODID_DELETE_WORKLOAD_IDENTITY_POOL)))
        .addMethod(
          getUndeleteWorkloadIdentityPoolMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityPoolRequest,
              cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPool>(
                service, METHODID_UNDELETE_WORKLOAD_IDENTITY_POOL)))
        .addMethod(
          getListWorkloadIdentityProvidersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersRequest,
              cloud.cbws.api.sts.v1alpha1.ListWorkloadIdentityProvidersResponse>(
                service, METHODID_LIST_WORKLOAD_IDENTITY_PROVIDERS)))
        .addMethod(
          getGetWorkloadIdentityProviderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.GetWorkloadIdentityProviderRequest,
              cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>(
                service, METHODID_GET_WORKLOAD_IDENTITY_PROVIDER)))
        .addMethod(
          getCreateWorkloadIdentityProviderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.CreateWorkloadIdentityProviderRequest,
              cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>(
                service, METHODID_CREATE_WORKLOAD_IDENTITY_PROVIDER)))
        .addMethod(
          getUpdateWorkloadIdentityProviderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.UpdateWorkloadIdentityProviderRequest,
              cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>(
                service, METHODID_UPDATE_WORKLOAD_IDENTITY_PROVIDER)))
        .addMethod(
          getDeleteWorkloadIdentityProviderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.DeleteWorkloadIdentityProviderRequest,
              cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>(
                service, METHODID_DELETE_WORKLOAD_IDENTITY_PROVIDER)))
        .addMethod(
          getUndeleteWorkloadIdentityProviderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.sts.v1alpha1.UndeleteWorkloadIdentityProviderRequest,
              cloud.cbws.api.sts.v1alpha1.WorkloadIdentityProvider>(
                service, METHODID_UNDELETE_WORKLOAD_IDENTITY_PROVIDER)))
        .build();
  }

  private static abstract class WorkloadIdentityPoolServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    WorkloadIdentityPoolServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cloud.cbws.api.sts.v1alpha1.WorkloadIdentityPoolsProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("WorkloadIdentityPoolService");
    }
  }

  private static final class WorkloadIdentityPoolServiceFileDescriptorSupplier
      extends WorkloadIdentityPoolServiceBaseDescriptorSupplier {
    WorkloadIdentityPoolServiceFileDescriptorSupplier() {}
  }

  private static final class WorkloadIdentityPoolServiceMethodDescriptorSupplier
      extends WorkloadIdentityPoolServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    WorkloadIdentityPoolServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (WorkloadIdentityPoolServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new WorkloadIdentityPoolServiceFileDescriptorSupplier())
              .addMethod(getListWorkloadIdentityPoolsMethod())
              .addMethod(getGetWorkloadIdentityPoolMethod())
              .addMethod(getCreateWorkloadIdentityPoolMethod())
              .addMethod(getUpdateWorkloadIdentityPoolMethod())
              .addMethod(getDeleteWorkloadIdentityPoolMethod())
              .addMethod(getUndeleteWorkloadIdentityPoolMethod())
              .addMethod(getListWorkloadIdentityProvidersMethod())
              .addMethod(getGetWorkloadIdentityProviderMethod())
              .addMethod(getCreateWorkloadIdentityProviderMethod())
              .addMethod(getUpdateWorkloadIdentityProviderMethod())
              .addMethod(getDeleteWorkloadIdentityProviderMethod())
              .addMethod(getUndeleteWorkloadIdentityProviderMethod())
              .build();
        }
      }
    }
    return result;
  }
}
