import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {


        class Shape {
            public Shape() {}
        }

        class SingleShape extends Shape {
            private int height;
            private String symbol;
            private int offset;

            public SingleShape(int height, char symbol, int offset) {
                this.height = height;
                this.symbol = String.valueOf(symbol);
                this.offset = offset;
            }

            public int getHeight() { return height; }
            public String getSymbol() { return symbol; }
            public int getOffset() { return offset; }
            public void setHeight(int h) { height = h; }
            public void setSymbol(char s) { symbol = String.valueOf(s); }
            public void setOffset(int off) { offset = off; }
        }

        class MixedShape extends Shape {
            private ArrayList<SingleShape> shapes;

            public MixedShape() {
                this.shapes = new ArrayList<>();
            }

            public MixedShape(ArrayList<SingleShape> shapes) {
                this.shapes = shapes;
            }

            public ArrayList<SingleShape> getShapes() { return shapes; }
            public void setShapes(ArrayList<SingleShape> s) { shapes = s; }
            public void addShape(SingleShape shape) { shapes.add(shape); }
        }

        class Triangle extends SingleShape {
            public Triangle(int height, char symbol, int offset) {
                super(height, symbol, offset);
            }
        }

        class Quadrangle extends SingleShape {
            private int width;

            public Quadrangle(int height, char symbol, int offset, int width) {
                super(height, symbol, offset);
                this.width = width;
            }

            public int getWidth() { return width; }
            public void setWidth(int w) { width = w; }
        }

        class Trapezoid extends Quadrangle {
            public Trapezoid(int height, char symbol, int offset, int width) {
                super(height, symbol, offset, width);
            }
        }

        class TriangleTopLeft extends Triangle {
            public TriangleTopLeft(int height, char symbol, int offset) {
                super(height, symbol, offset);
            }
        }

        class TriangleTopRight extends Triangle {
            public TriangleTopRight(int height, char symbol, int offset) {
                super(height, symbol, offset);
            }
        }

        class TriangleBottomRight extends Triangle {
            public TriangleBottomRight(int height, char symbol, int offset) {
                super(height, symbol, offset);
            }
        }

        class TriangleBottomLeft extends Triangle {
            public TriangleBottomLeft(int height, char symbol, int offset) {
                super(height, symbol, offset);
            }
        }

        class Rectangle extends Quadrangle {
            public Rectangle(int height, char symbol, int offset, int width) {
                super(height, symbol, offset, width);
            }
        }

        class HorizontalTriangle extends Triangle {
            public HorizontalTriangle(int height, char symbol, int offset) {
                super(height, symbol, offset);
            }
        }

        class HorizontalTrapezoid extends Trapezoid {
            public HorizontalTrapezoid(int height, char symbol, int offset, int width) {
                super(height, symbol, offset, width);
            }
        }

        class HorizontalTriangleBaseLeft extends MixedShape {
            public HorizontalTriangleBaseLeft() { super(); }
            public HorizontalTriangleBaseLeft(ArrayList<SingleShape> shapes) { super(shapes); }
        }

        class HorizontalTriangleBaseRight extends MixedShape {
            public HorizontalTriangleBaseRight() { super(); }
            public HorizontalTriangleBaseRight(ArrayList<SingleShape> shapes) { super(shapes); }
        }

        class ParalelogramRight extends Quadrangle {
            public ParalelogramRight(int height, char symbol, int offset, int width) {
                super(height, symbol, offset, width);
            }
        }

        class ParalelogramLeft extends Quadrangle {
            public ParalelogramLeft(int height, char symbol, int offset, int width) {
                super(height, symbol, offset, width);
            }
        }

        class TrapezoidBaseLeft extends Trapezoid {
            public TrapezoidBaseLeft(int height, char symbol, int offset, int width) {
                super(height, symbol, offset, width);
            }
        }

        class TrapezoidBaseRight extends Trapezoid {
            public TrapezoidBaseRight(int height, char symbol, int offset, int width) {
                super(height, symbol, offset, width);
            }
        }

        class InvertedTrapezoidLeft extends Trapezoid {
            public InvertedTrapezoidLeft(int height, char symbol, int offset, int width) {
                super(height, symbol, offset, width);
            }
        }

        class InvertedTrapezoidRight extends Trapezoid {
            public InvertedTrapezoidRight(int height, char symbol, int offset, int width) {
                super(height, symbol, offset, width);
            }
        }

        class Rocket extends MixedShape {
            public Rocket() { super(); }
            public Rocket(ArrayList<SingleShape> shapes) { super(shapes); }
        }

        class Tree extends MixedShape {
            public Tree() { super(); }
            public Tree(ArrayList<SingleShape> shapes) { super(shapes); }
        }
    }
}