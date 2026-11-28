package cloud.cbws.api.registry.v1alpha1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Manages a project's container registry: its repositories, and the images and manifests in
 * them.
 * Images are pushed, pulled and deleted with the OCI Distribution API at
 * `{region}.registry.cbws.cloud`, for example with `docker push`, not with this API.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class RegistryServiceGrpc {

  private RegistryServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "cbws.registry.v1alpha1.RegistryService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest,
      cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse> getListRepositoriesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRepositories",
      requestType = cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest.class,
      responseType = cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest,
      cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse> getListRepositoriesMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest, cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse> getListRepositoriesMethod;
    if ((getListRepositoriesMethod = RegistryServiceGrpc.getListRepositoriesMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getListRepositoriesMethod = RegistryServiceGrpc.getListRepositoriesMethod) == null) {
          RegistryServiceGrpc.getListRepositoriesMethod = getListRepositoriesMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest, cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRepositories"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("ListRepositories"))
              .build();
        }
      }
    }
    return getListRepositoriesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest,
      cloud.cbws.api.registry.v1alpha1.Repository> getGetRepositoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRepository",
      requestType = cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest.class,
      responseType = cloud.cbws.api.registry.v1alpha1.Repository.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest,
      cloud.cbws.api.registry.v1alpha1.Repository> getGetRepositoryMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest, cloud.cbws.api.registry.v1alpha1.Repository> getGetRepositoryMethod;
    if ((getGetRepositoryMethod = RegistryServiceGrpc.getGetRepositoryMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getGetRepositoryMethod = RegistryServiceGrpc.getGetRepositoryMethod) == null) {
          RegistryServiceGrpc.getGetRepositoryMethod = getGetRepositoryMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest, cloud.cbws.api.registry.v1alpha1.Repository>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRepository"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.Repository.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("GetRepository"))
              .build();
        }
      }
    }
    return getGetRepositoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest,
      com.google.longrunning.Operation> getCreateRepositoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateRepository",
      requestType = cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest,
      com.google.longrunning.Operation> getCreateRepositoryMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest, com.google.longrunning.Operation> getCreateRepositoryMethod;
    if ((getCreateRepositoryMethod = RegistryServiceGrpc.getCreateRepositoryMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getCreateRepositoryMethod = RegistryServiceGrpc.getCreateRepositoryMethod) == null) {
          RegistryServiceGrpc.getCreateRepositoryMethod = getCreateRepositoryMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateRepository"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("CreateRepository"))
              .build();
        }
      }
    }
    return getCreateRepositoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest,
      com.google.longrunning.Operation> getUpdateRepositoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRepository",
      requestType = cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest,
      com.google.longrunning.Operation> getUpdateRepositoryMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest, com.google.longrunning.Operation> getUpdateRepositoryMethod;
    if ((getUpdateRepositoryMethod = RegistryServiceGrpc.getUpdateRepositoryMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getUpdateRepositoryMethod = RegistryServiceGrpc.getUpdateRepositoryMethod) == null) {
          RegistryServiceGrpc.getUpdateRepositoryMethod = getUpdateRepositoryMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRepository"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("UpdateRepository"))
              .build();
        }
      }
    }
    return getUpdateRepositoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest,
      com.google.longrunning.Operation> getDeleteRepositoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteRepository",
      requestType = cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest.class,
      responseType = com.google.longrunning.Operation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest,
      com.google.longrunning.Operation> getDeleteRepositoryMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest, com.google.longrunning.Operation> getDeleteRepositoryMethod;
    if ((getDeleteRepositoryMethod = RegistryServiceGrpc.getDeleteRepositoryMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getDeleteRepositoryMethod = RegistryServiceGrpc.getDeleteRepositoryMethod) == null) {
          RegistryServiceGrpc.getDeleteRepositoryMethod = getDeleteRepositoryMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest, com.google.longrunning.Operation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteRepository"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.longrunning.Operation.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("DeleteRepository"))
              .build();
        }
      }
    }
    return getDeleteRepositoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest,
      cloud.cbws.api.iam.policy.v1alpha1.Policy> getGetPolicyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPolicy",
      requestType = cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest.class,
      responseType = cloud.cbws.api.iam.policy.v1alpha1.Policy.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest,
      cloud.cbws.api.iam.policy.v1alpha1.Policy> getGetPolicyMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest, cloud.cbws.api.iam.policy.v1alpha1.Policy> getGetPolicyMethod;
    if ((getGetPolicyMethod = RegistryServiceGrpc.getGetPolicyMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getGetPolicyMethod = RegistryServiceGrpc.getGetPolicyMethod) == null) {
          RegistryServiceGrpc.getGetPolicyMethod = getGetPolicyMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest, cloud.cbws.api.iam.policy.v1alpha1.Policy>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPolicy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.Policy.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("GetPolicy"))
              .build();
        }
      }
    }
    return getGetPolicyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest,
      cloud.cbws.api.iam.policy.v1alpha1.Policy> getSetPolicyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetPolicy",
      requestType = cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest.class,
      responseType = cloud.cbws.api.iam.policy.v1alpha1.Policy.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest,
      cloud.cbws.api.iam.policy.v1alpha1.Policy> getSetPolicyMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest, cloud.cbws.api.iam.policy.v1alpha1.Policy> getSetPolicyMethod;
    if ((getSetPolicyMethod = RegistryServiceGrpc.getSetPolicyMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getSetPolicyMethod = RegistryServiceGrpc.getSetPolicyMethod) == null) {
          RegistryServiceGrpc.getSetPolicyMethod = getSetPolicyMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest, cloud.cbws.api.iam.policy.v1alpha1.Policy>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetPolicy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.Policy.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("SetPolicy"))
              .build();
        }
      }
    }
    return getSetPolicyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest,
      cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> getTestPermissionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TestPermissions",
      requestType = cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest.class,
      responseType = cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest,
      cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> getTestPermissionsMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest, cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> getTestPermissionsMethod;
    if ((getTestPermissionsMethod = RegistryServiceGrpc.getTestPermissionsMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getTestPermissionsMethod = RegistryServiceGrpc.getTestPermissionsMethod) == null) {
          RegistryServiceGrpc.getTestPermissionsMethod = getTestPermissionsMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest, cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TestPermissions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("TestPermissions"))
              .build();
        }
      }
    }
    return getTestPermissionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.ListImagesRequest,
      cloud.cbws.api.registry.v1alpha1.ListImagesResponse> getListImagesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListImages",
      requestType = cloud.cbws.api.registry.v1alpha1.ListImagesRequest.class,
      responseType = cloud.cbws.api.registry.v1alpha1.ListImagesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.ListImagesRequest,
      cloud.cbws.api.registry.v1alpha1.ListImagesResponse> getListImagesMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.ListImagesRequest, cloud.cbws.api.registry.v1alpha1.ListImagesResponse> getListImagesMethod;
    if ((getListImagesMethod = RegistryServiceGrpc.getListImagesMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getListImagesMethod = RegistryServiceGrpc.getListImagesMethod) == null) {
          RegistryServiceGrpc.getListImagesMethod = getListImagesMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.registry.v1alpha1.ListImagesRequest, cloud.cbws.api.registry.v1alpha1.ListImagesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListImages"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.ListImagesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.ListImagesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("ListImages"))
              .build();
        }
      }
    }
    return getListImagesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.GetImageRequest,
      cloud.cbws.api.registry.v1alpha1.Image> getGetImageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetImage",
      requestType = cloud.cbws.api.registry.v1alpha1.GetImageRequest.class,
      responseType = cloud.cbws.api.registry.v1alpha1.Image.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.GetImageRequest,
      cloud.cbws.api.registry.v1alpha1.Image> getGetImageMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.GetImageRequest, cloud.cbws.api.registry.v1alpha1.Image> getGetImageMethod;
    if ((getGetImageMethod = RegistryServiceGrpc.getGetImageMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getGetImageMethod = RegistryServiceGrpc.getGetImageMethod) == null) {
          RegistryServiceGrpc.getGetImageMethod = getGetImageMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.registry.v1alpha1.GetImageRequest, cloud.cbws.api.registry.v1alpha1.Image>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetImage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.GetImageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.Image.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("GetImage"))
              .build();
        }
      }
    }
    return getGetImageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.ListManifestsRequest,
      cloud.cbws.api.registry.v1alpha1.ListManifestsResponse> getListManifestsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListManifests",
      requestType = cloud.cbws.api.registry.v1alpha1.ListManifestsRequest.class,
      responseType = cloud.cbws.api.registry.v1alpha1.ListManifestsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.ListManifestsRequest,
      cloud.cbws.api.registry.v1alpha1.ListManifestsResponse> getListManifestsMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.ListManifestsRequest, cloud.cbws.api.registry.v1alpha1.ListManifestsResponse> getListManifestsMethod;
    if ((getListManifestsMethod = RegistryServiceGrpc.getListManifestsMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getListManifestsMethod = RegistryServiceGrpc.getListManifestsMethod) == null) {
          RegistryServiceGrpc.getListManifestsMethod = getListManifestsMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.registry.v1alpha1.ListManifestsRequest, cloud.cbws.api.registry.v1alpha1.ListManifestsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListManifests"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.ListManifestsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.ListManifestsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("ListManifests"))
              .build();
        }
      }
    }
    return getListManifestsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.GetManifestRequest,
      cloud.cbws.api.registry.v1alpha1.Manifest> getGetManifestMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetManifest",
      requestType = cloud.cbws.api.registry.v1alpha1.GetManifestRequest.class,
      responseType = cloud.cbws.api.registry.v1alpha1.Manifest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.GetManifestRequest,
      cloud.cbws.api.registry.v1alpha1.Manifest> getGetManifestMethod() {
    io.grpc.MethodDescriptor<cloud.cbws.api.registry.v1alpha1.GetManifestRequest, cloud.cbws.api.registry.v1alpha1.Manifest> getGetManifestMethod;
    if ((getGetManifestMethod = RegistryServiceGrpc.getGetManifestMethod) == null) {
      synchronized (RegistryServiceGrpc.class) {
        if ((getGetManifestMethod = RegistryServiceGrpc.getGetManifestMethod) == null) {
          RegistryServiceGrpc.getGetManifestMethod = getGetManifestMethod =
              io.grpc.MethodDescriptor.<cloud.cbws.api.registry.v1alpha1.GetManifestRequest, cloud.cbws.api.registry.v1alpha1.Manifest>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetManifest"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.GetManifestRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cloud.cbws.api.registry.v1alpha1.Manifest.getDefaultInstance()))
              .setSchemaDescriptor(new RegistryServiceMethodDescriptorSupplier("GetManifest"))
              .build();
        }
      }
    }
    return getGetManifestMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RegistryServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RegistryServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RegistryServiceStub>() {
        @java.lang.Override
        public RegistryServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RegistryServiceStub(channel, callOptions);
        }
      };
    return RegistryServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static RegistryServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RegistryServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RegistryServiceBlockingV2Stub>() {
        @java.lang.Override
        public RegistryServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RegistryServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return RegistryServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RegistryServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RegistryServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RegistryServiceBlockingStub>() {
        @java.lang.Override
        public RegistryServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RegistryServiceBlockingStub(channel, callOptions);
        }
      };
    return RegistryServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RegistryServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RegistryServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RegistryServiceFutureStub>() {
        @java.lang.Override
        public RegistryServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RegistryServiceFutureStub(channel, callOptions);
        }
      };
    return RegistryServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Manages a project's container registry: its repositories, and the images and manifests in
   * them.
   * Images are pushed, pulled and deleted with the OCI Distribution API at
   * `{region}.registry.cbws.cloud`, for example with `docker push`, not with this API.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Lists the repositories in a region, or in every region of a project.
     * </pre>
     */
    default void listRepositories(cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRepositoriesMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets a repository.
     * </pre>
     */
    default void getRepository(cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.Repository> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRepositoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * Creates a repository.
     * </pre>
     */
    default void createRepository(cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateRepositoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * Changes the description or the labels of a repository.
     * </pre>
     */
    default void updateRepository(cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRepositoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * Deletes an empty repository, and its IAM policy with it, so a repository created later under
     * the same name starts without any of its bindings.
     * </pre>
     */
    default void deleteRepository(cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteRepositoryMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets the IAM policy of a repository. Requires
     * `registry.cbws.cloud/Repository/getIAMPolicy` on the repository.
     * The `resource` is the resource name of a repository, such as
     * `projects/my-project-123/regions/nl-ein/repositories/releases`. A binding on a repository
     * applies to every image in it, and adds to what bindings on the project grant.
     * A binding of the member `public` lets anyone pull the repository's images, including a client
     * that presents no credentials. Only pulling is ever granted that way, whatever the role.
     * </pre>
     */
    default void getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPolicyMethod(), responseObserver);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a repository. Requires
     * `registry.cbws.cloud/Repository/setIAMPolicy` on the repository. The accepted resources are
     * the same as for [GetPolicy][cbws.registry.v1alpha1.RegistryService.GetPolicy].
     * </pre>
     */
    default void setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetPolicyMethod(), responseObserver);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller has on a repository. The accepted resources
     * are the same as for [GetPolicy][cbws.registry.v1alpha1.RegistryService.GetPolicy].
     * </pre>
     */
    default void testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTestPermissionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lists the images in a repository.
     * </pre>
     */
    default void listImages(cloud.cbws.api.registry.v1alpha1.ListImagesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.ListImagesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListImagesMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets an image.
     * </pre>
     */
    default void getImage(cloud.cbws.api.registry.v1alpha1.GetImageRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.Image> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetImageMethod(), responseObserver);
    }

    /**
     * <pre>
     * Lists the manifests pushed to an image, most recently pushed first.
     * </pre>
     */
    default void listManifests(cloud.cbws.api.registry.v1alpha1.ListManifestsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.ListManifestsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListManifestsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Gets a manifest, by its digest or by a tag.
     * </pre>
     */
    default void getManifest(cloud.cbws.api.registry.v1alpha1.GetManifestRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.Manifest> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetManifestMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service RegistryService.
   * <pre>
   * Manages a project's container registry: its repositories, and the images and manifests in
   * them.
   * Images are pushed, pulled and deleted with the OCI Distribution API at
   * `{region}.registry.cbws.cloud`, for example with `docker push`, not with this API.
   * </pre>
   */
  public static abstract class RegistryServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return RegistryServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service RegistryService.
   * <pre>
   * Manages a project's container registry: its repositories, and the images and manifests in
   * them.
   * Images are pushed, pulled and deleted with the OCI Distribution API at
   * `{region}.registry.cbws.cloud`, for example with `docker push`, not with this API.
   * </pre>
   */
  public static final class RegistryServiceStub
      extends io.grpc.stub.AbstractAsyncStub<RegistryServiceStub> {
    private RegistryServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegistryServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RegistryServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the repositories in a region, or in every region of a project.
     * </pre>
     */
    public void listRepositories(cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRepositoriesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets a repository.
     * </pre>
     */
    public void getRepository(cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.Repository> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRepositoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Creates a repository.
     * </pre>
     */
    public void createRepository(cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateRepositoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Changes the description or the labels of a repository.
     * </pre>
     */
    public void updateRepository(cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRepositoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Deletes an empty repository, and its IAM policy with it, so a repository created later under
     * the same name starts without any of its bindings.
     * </pre>
     */
    public void deleteRepository(cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest request,
        io.grpc.stub.StreamObserver<com.google.longrunning.Operation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteRepositoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets the IAM policy of a repository. Requires
     * `registry.cbws.cloud/Repository/getIAMPolicy` on the repository.
     * The `resource` is the resource name of a repository, such as
     * `projects/my-project-123/regions/nl-ein/repositories/releases`. A binding on a repository
     * applies to every image in it, and adds to what bindings on the project grant.
     * A binding of the member `public` lets anyone pull the repository's images, including a client
     * that presents no credentials. Only pulling is ever granted that way, whatever the role.
     * </pre>
     */
    public void getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPolicyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a repository. Requires
     * `registry.cbws.cloud/Repository/setIAMPolicy` on the repository. The accepted resources are
     * the same as for [GetPolicy][cbws.registry.v1alpha1.RegistryService.GetPolicy].
     * </pre>
     */
    public void setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetPolicyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller has on a repository. The accepted resources
     * are the same as for [GetPolicy][cbws.registry.v1alpha1.RegistryService.GetPolicy].
     * </pre>
     */
    public void testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTestPermissionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lists the images in a repository.
     * </pre>
     */
    public void listImages(cloud.cbws.api.registry.v1alpha1.ListImagesRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.ListImagesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListImagesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets an image.
     * </pre>
     */
    public void getImage(cloud.cbws.api.registry.v1alpha1.GetImageRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.Image> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetImageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Lists the manifests pushed to an image, most recently pushed first.
     * </pre>
     */
    public void listManifests(cloud.cbws.api.registry.v1alpha1.ListManifestsRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.ListManifestsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListManifestsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Gets a manifest, by its digest or by a tag.
     * </pre>
     */
    public void getManifest(cloud.cbws.api.registry.v1alpha1.GetManifestRequest request,
        io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.Manifest> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetManifestMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service RegistryService.
   * <pre>
   * Manages a project's container registry: its repositories, and the images and manifests in
   * them.
   * Images are pushed, pulled and deleted with the OCI Distribution API at
   * `{region}.registry.cbws.cloud`, for example with `docker push`, not with this API.
   * </pre>
   */
  public static final class RegistryServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<RegistryServiceBlockingV2Stub> {
    private RegistryServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegistryServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RegistryServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the repositories in a region, or in every region of a project.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse listRepositories(cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListRepositoriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a repository.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.Repository getRepository(cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetRepositoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Creates a repository.
     * </pre>
     */
    public com.google.longrunning.Operation createRepository(cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateRepositoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Changes the description or the labels of a repository.
     * </pre>
     */
    public com.google.longrunning.Operation updateRepository(cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateRepositoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Deletes an empty repository, and its IAM policy with it, so a repository created later under
     * the same name starts without any of its bindings.
     * </pre>
     */
    public com.google.longrunning.Operation deleteRepository(cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteRepositoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets the IAM policy of a repository. Requires
     * `registry.cbws.cloud/Repository/getIAMPolicy` on the repository.
     * The `resource` is the resource name of a repository, such as
     * `projects/my-project-123/regions/nl-ein/repositories/releases`. A binding on a repository
     * applies to every image in it, and adds to what bindings on the project grant.
     * A binding of the member `public` lets anyone pull the repository's images, including a client
     * that presents no credentials. Only pulling is ever granted that way, whatever the role.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a repository. Requires
     * `registry.cbws.cloud/Repository/setIAMPolicy` on the repository. The accepted resources are
     * the same as for [GetPolicy][cbws.registry.v1alpha1.RegistryService.GetPolicy].
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller has on a repository. The accepted resources
     * are the same as for [GetPolicy][cbws.registry.v1alpha1.RegistryService.GetPolicy].
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getTestPermissionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the images in a repository.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.ListImagesResponse listImages(cloud.cbws.api.registry.v1alpha1.ListImagesRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListImagesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets an image.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.Image getImage(cloud.cbws.api.registry.v1alpha1.GetImageRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetImageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the manifests pushed to an image, most recently pushed first.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.ListManifestsResponse listManifests(cloud.cbws.api.registry.v1alpha1.ListManifestsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListManifestsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a manifest, by its digest or by a tag.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.Manifest getManifest(cloud.cbws.api.registry.v1alpha1.GetManifestRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetManifestMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service RegistryService.
   * <pre>
   * Manages a project's container registry: its repositories, and the images and manifests in
   * them.
   * Images are pushed, pulled and deleted with the OCI Distribution API at
   * `{region}.registry.cbws.cloud`, for example with `docker push`, not with this API.
   * </pre>
   */
  public static final class RegistryServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<RegistryServiceBlockingStub> {
    private RegistryServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegistryServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RegistryServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the repositories in a region, or in every region of a project.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse listRepositories(cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRepositoriesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a repository.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.Repository getRepository(cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRepositoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Creates a repository.
     * </pre>
     */
    public com.google.longrunning.Operation createRepository(cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateRepositoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Changes the description or the labels of a repository.
     * </pre>
     */
    public com.google.longrunning.Operation updateRepository(cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRepositoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Deletes an empty repository, and its IAM policy with it, so a repository created later under
     * the same name starts without any of its bindings.
     * </pre>
     */
    public com.google.longrunning.Operation deleteRepository(cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteRepositoryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets the IAM policy of a repository. Requires
     * `registry.cbws.cloud/Repository/getIAMPolicy` on the repository.
     * The `resource` is the resource name of a repository, such as
     * `projects/my-project-123/regions/nl-ein/repositories/releases`. A binding on a repository
     * applies to every image in it, and adds to what bindings on the project grant.
     * A binding of the member `public` lets anyone pull the repository's images, including a client
     * that presents no credentials. Only pulling is ever granted that way, whatever the role.
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy getPolicy(cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a repository. Requires
     * `registry.cbws.cloud/Repository/setIAMPolicy` on the repository. The accepted resources are
     * the same as for [GetPolicy][cbws.registry.v1alpha1.RegistryService.GetPolicy].
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.Policy setPolicy(cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetPolicyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller has on a repository. The accepted resources
     * are the same as for [GetPolicy][cbws.registry.v1alpha1.RegistryService.GetPolicy].
     * </pre>
     */
    public cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse testPermissions(cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTestPermissionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the images in a repository.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.ListImagesResponse listImages(cloud.cbws.api.registry.v1alpha1.ListImagesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListImagesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets an image.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.Image getImage(cloud.cbws.api.registry.v1alpha1.GetImageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetImageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Lists the manifests pushed to an image, most recently pushed first.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.ListManifestsResponse listManifests(cloud.cbws.api.registry.v1alpha1.ListManifestsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListManifestsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Gets a manifest, by its digest or by a tag.
     * </pre>
     */
    public cloud.cbws.api.registry.v1alpha1.Manifest getManifest(cloud.cbws.api.registry.v1alpha1.GetManifestRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetManifestMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service RegistryService.
   * <pre>
   * Manages a project's container registry: its repositories, and the images and manifests in
   * them.
   * Images are pushed, pulled and deleted with the OCI Distribution API at
   * `{region}.registry.cbws.cloud`, for example with `docker push`, not with this API.
   * </pre>
   */
  public static final class RegistryServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<RegistryServiceFutureStub> {
    private RegistryServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegistryServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RegistryServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Lists the repositories in a region, or in every region of a project.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse> listRepositories(
        cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRepositoriesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets a repository.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.registry.v1alpha1.Repository> getRepository(
        cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRepositoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Creates a repository.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> createRepository(
        cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateRepositoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Changes the description or the labels of a repository.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> updateRepository(
        cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRepositoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Deletes an empty repository, and its IAM policy with it, so a repository created later under
     * the same name starts without any of its bindings.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.longrunning.Operation> deleteRepository(
        cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteRepositoryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets the IAM policy of a repository. Requires
     * `registry.cbws.cloud/Repository/getIAMPolicy` on the repository.
     * The `resource` is the resource name of a repository, such as
     * `projects/my-project-123/regions/nl-ein/repositories/releases`. A binding on a repository
     * applies to every image in it, and adds to what bindings on the project grant.
     * A binding of the member `public` lets anyone pull the repository's images, including a client
     * that presents no credentials. Only pulling is ever granted that way, whatever the role.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.iam.policy.v1alpha1.Policy> getPolicy(
        cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPolicyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Replaces the IAM policy of a repository. Requires
     * `registry.cbws.cloud/Repository/setIAMPolicy` on the repository. The accepted resources are
     * the same as for [GetPolicy][cbws.registry.v1alpha1.RegistryService.GetPolicy].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.iam.policy.v1alpha1.Policy> setPolicy(
        cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetPolicyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Returns which of the given permissions the caller has on a repository. The accepted resources
     * are the same as for [GetPolicy][cbws.registry.v1alpha1.RegistryService.GetPolicy].
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse> testPermissions(
        cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTestPermissionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lists the images in a repository.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.registry.v1alpha1.ListImagesResponse> listImages(
        cloud.cbws.api.registry.v1alpha1.ListImagesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListImagesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets an image.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.registry.v1alpha1.Image> getImage(
        cloud.cbws.api.registry.v1alpha1.GetImageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetImageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Lists the manifests pushed to an image, most recently pushed first.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.registry.v1alpha1.ListManifestsResponse> listManifests(
        cloud.cbws.api.registry.v1alpha1.ListManifestsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListManifestsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Gets a manifest, by its digest or by a tag.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<cloud.cbws.api.registry.v1alpha1.Manifest> getManifest(
        cloud.cbws.api.registry.v1alpha1.GetManifestRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetManifestMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_REPOSITORIES = 0;
  private static final int METHODID_GET_REPOSITORY = 1;
  private static final int METHODID_CREATE_REPOSITORY = 2;
  private static final int METHODID_UPDATE_REPOSITORY = 3;
  private static final int METHODID_DELETE_REPOSITORY = 4;
  private static final int METHODID_GET_POLICY = 5;
  private static final int METHODID_SET_POLICY = 6;
  private static final int METHODID_TEST_PERMISSIONS = 7;
  private static final int METHODID_LIST_IMAGES = 8;
  private static final int METHODID_GET_IMAGE = 9;
  private static final int METHODID_LIST_MANIFESTS = 10;
  private static final int METHODID_GET_MANIFEST = 11;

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
        case METHODID_LIST_REPOSITORIES:
          serviceImpl.listRepositories((cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse>) responseObserver);
          break;
        case METHODID_GET_REPOSITORY:
          serviceImpl.getRepository((cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.Repository>) responseObserver);
          break;
        case METHODID_CREATE_REPOSITORY:
          serviceImpl.createRepository((cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_UPDATE_REPOSITORY:
          serviceImpl.updateRepository((cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_DELETE_REPOSITORY:
          serviceImpl.deleteRepository((cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest) request,
              (io.grpc.stub.StreamObserver<com.google.longrunning.Operation>) responseObserver);
          break;
        case METHODID_GET_POLICY:
          serviceImpl.getPolicy((cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy>) responseObserver);
          break;
        case METHODID_SET_POLICY:
          serviceImpl.setPolicy((cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.Policy>) responseObserver);
          break;
        case METHODID_TEST_PERMISSIONS:
          serviceImpl.testPermissions((cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse>) responseObserver);
          break;
        case METHODID_LIST_IMAGES:
          serviceImpl.listImages((cloud.cbws.api.registry.v1alpha1.ListImagesRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.ListImagesResponse>) responseObserver);
          break;
        case METHODID_GET_IMAGE:
          serviceImpl.getImage((cloud.cbws.api.registry.v1alpha1.GetImageRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.Image>) responseObserver);
          break;
        case METHODID_LIST_MANIFESTS:
          serviceImpl.listManifests((cloud.cbws.api.registry.v1alpha1.ListManifestsRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.ListManifestsResponse>) responseObserver);
          break;
        case METHODID_GET_MANIFEST:
          serviceImpl.getManifest((cloud.cbws.api.registry.v1alpha1.GetManifestRequest) request,
              (io.grpc.stub.StreamObserver<cloud.cbws.api.registry.v1alpha1.Manifest>) responseObserver);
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
          getListRepositoriesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.registry.v1alpha1.ListRepositoriesRequest,
              cloud.cbws.api.registry.v1alpha1.ListRepositoriesResponse>(
                service, METHODID_LIST_REPOSITORIES)))
        .addMethod(
          getGetRepositoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.registry.v1alpha1.GetRepositoryRequest,
              cloud.cbws.api.registry.v1alpha1.Repository>(
                service, METHODID_GET_REPOSITORY)))
        .addMethod(
          getCreateRepositoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.registry.v1alpha1.CreateRepositoryRequest,
              com.google.longrunning.Operation>(
                service, METHODID_CREATE_REPOSITORY)))
        .addMethod(
          getUpdateRepositoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.registry.v1alpha1.UpdateRepositoryRequest,
              com.google.longrunning.Operation>(
                service, METHODID_UPDATE_REPOSITORY)))
        .addMethod(
          getDeleteRepositoryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.registry.v1alpha1.DeleteRepositoryRequest,
              com.google.longrunning.Operation>(
                service, METHODID_DELETE_REPOSITORY)))
        .addMethod(
          getGetPolicyMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.iam.policy.v1alpha1.GetPolicyRequest,
              cloud.cbws.api.iam.policy.v1alpha1.Policy>(
                service, METHODID_GET_POLICY)))
        .addMethod(
          getSetPolicyMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.iam.policy.v1alpha1.SetPolicyRequest,
              cloud.cbws.api.iam.policy.v1alpha1.Policy>(
                service, METHODID_SET_POLICY)))
        .addMethod(
          getTestPermissionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsRequest,
              cloud.cbws.api.iam.policy.v1alpha1.TestPermissionsResponse>(
                service, METHODID_TEST_PERMISSIONS)))
        .addMethod(
          getListImagesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.registry.v1alpha1.ListImagesRequest,
              cloud.cbws.api.registry.v1alpha1.ListImagesResponse>(
                service, METHODID_LIST_IMAGES)))
        .addMethod(
          getGetImageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.registry.v1alpha1.GetImageRequest,
              cloud.cbws.api.registry.v1alpha1.Image>(
                service, METHODID_GET_IMAGE)))
        .addMethod(
          getListManifestsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.registry.v1alpha1.ListManifestsRequest,
              cloud.cbws.api.registry.v1alpha1.ListManifestsResponse>(
                service, METHODID_LIST_MANIFESTS)))
        .addMethod(
          getGetManifestMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              cloud.cbws.api.registry.v1alpha1.GetManifestRequest,
              cloud.cbws.api.registry.v1alpha1.Manifest>(
                service, METHODID_GET_MANIFEST)))
        .build();
  }

  private static abstract class RegistryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RegistryServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cloud.cbws.api.registry.v1alpha1.RegistryProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RegistryService");
    }
  }

  private static final class RegistryServiceFileDescriptorSupplier
      extends RegistryServiceBaseDescriptorSupplier {
    RegistryServiceFileDescriptorSupplier() {}
  }

  private static final class RegistryServiceMethodDescriptorSupplier
      extends RegistryServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    RegistryServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (RegistryServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RegistryServiceFileDescriptorSupplier())
              .addMethod(getListRepositoriesMethod())
              .addMethod(getGetRepositoryMethod())
              .addMethod(getCreateRepositoryMethod())
              .addMethod(getUpdateRepositoryMethod())
              .addMethod(getDeleteRepositoryMethod())
              .addMethod(getGetPolicyMethod())
              .addMethod(getSetPolicyMethod())
              .addMethod(getTestPermissionsMethod())
              .addMethod(getListImagesMethod())
              .addMethod(getGetImageMethod())
              .addMethod(getListManifestsMethod())
              .addMethod(getGetManifestMethod())
              .build();
        }
      }
    }
    return result;
  }
}
